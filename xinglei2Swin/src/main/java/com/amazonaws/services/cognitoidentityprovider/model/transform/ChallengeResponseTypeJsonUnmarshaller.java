package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ChallengeResponseType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class ChallengeResponseTypeJsonUnmarshaller implements Unmarshaller<ChallengeResponseType, JsonUnmarshallerContext> {
    private static ChallengeResponseTypeJsonUnmarshaller instance;

    ChallengeResponseTypeJsonUnmarshaller() {
    }

    public ChallengeResponseType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (reader.isContainer()) {
            ChallengeResponseType challengeResponseType = new ChallengeResponseType();
            reader.beginObject();
            while (reader.hasNext()) {
                String nextName = reader.nextName();
                if (nextName.equals("ChallengeName")) {
                    challengeResponseType.setChallengeName(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else if (nextName.equals("ChallengeResponse")) {
                    challengeResponseType.setChallengeResponse(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
                } else {
                    reader.skipValue();
                }
            }
            reader.endObject();
            return challengeResponseType;
        }
        reader.skipValue();
        return null;
    }

    public static ChallengeResponseTypeJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new ChallengeResponseTypeJsonUnmarshaller();
        }
        return instance;
    }
}
