package org.example;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;

import java.util.HashMap;
import java.util.Map;


public class DynamoDB {

    public static void main(String[] args) {
        // DynamoDBクライアント作成（Credentialは環境変数 or ~/.aws/credentials を使用）
        DynamoDbClient client = DynamoDbClient.builder()
                .region(Region.AP_NORTHEAST_1) // 例: 東京リージョン
                .build();

        // アイテムデータ
        Map<String, AttributeValue> itemValues = new HashMap<>();
        itemValues.put("Orders", AttributeValue.builder().n("0001").build());
        itemValues.put("userId", AttributeValue.builder().s("1001").build());
        itemValues.put("name", AttributeValue.builder().s("hoge").build());

        // PutItemリクエスト
        PutItemRequest request = PutItemRequest.builder()
                .tableName("Orders")
                .item(itemValues)
                .build();

        try {
            client.putItem(request);
            System.out.println("PutItem 成功");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            client.close();
        }
    }
}
