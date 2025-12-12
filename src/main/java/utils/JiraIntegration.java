package utils;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.StringEntity;

public class JiraIntegration {

    private static String jiraUrl = ConfigReader.get("jiraUrl"); // e.g. https://your-domain.atlassian.net
    private static String email = ConfigReader.get("jiraEmail");
    private static String apiToken = ConfigReader.get("jiraApiToken");
    private static String projectKey = ConfigReader.get("jiraProjectKey");
    private static String issueType = ConfigReader.get("jiraIssueType");

    public static String createIssue(String summary, String description) {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            String auth = email + ":" + apiToken;
            String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());

            String api = jiraUrl + "/rest/api/2/issue";
            HttpPost post = new HttpPost(api);
            post.setHeader("Authorization", "Basic " + encodedAuth);
            post.setHeader("Content-Type", "application/json");

            Map<String, Object> payload = new HashMap<>();
            Map<String, Object> fields = new HashMap<>();
            Map<String, String> project = new HashMap<>();
            project.put("key", projectKey);
            Map<String, String> itype = new HashMap<>();
            itype.put("name", issueType);

            fields.put("project", project);
            fields.put("summary", summary);
            fields.put("description", description);
            fields.put("issuetype", itype);

            payload.put("fields", fields);

            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(payload);
            post.setEntity(new StringEntity(json));

            try (var response = client.execute(post)) {
                int status = response.getCode();
                String body = new String(response.getEntity().getContent().readAllBytes());
                if (status >= 200 && status < 300) {
                    // return response body (contains created issue key)
                    return body;
                } else {
                    System.err.println("Failed to create Jira issue. Status: " + status + " Body: " + body);
                    return null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
