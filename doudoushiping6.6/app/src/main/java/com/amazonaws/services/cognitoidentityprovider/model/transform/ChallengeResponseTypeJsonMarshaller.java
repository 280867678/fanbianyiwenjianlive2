package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ChallengeResponseType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class ChallengeResponseTypeJsonMarshaller {

    /* renamed from: a */
    private static ChallengeResponseTypeJsonMarshaller f7958a;

    ChallengeResponseTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64212a(ChallengeResponseType challengeResponseType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (challengeResponseType.getChallengeName() != null) {
            String challengeName = challengeResponseType.getChallengeName();
            awsJsonWriter.mo61786a("ChallengeName");
            awsJsonWriter.mo61781b(challengeName);
        }
        if (challengeResponseType.getChallengeResponse() != null) {
            String challengeResponse = challengeResponseType.getChallengeResponse();
            awsJsonWriter.mo61786a("ChallengeResponse");
            awsJsonWriter.mo61781b(challengeResponse);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static ChallengeResponseTypeJsonMarshaller m64213a() {
        if (f7958a == null) {
            f7958a = new ChallengeResponseTypeJsonMarshaller();
        }
        return f7958a;
    }
}
