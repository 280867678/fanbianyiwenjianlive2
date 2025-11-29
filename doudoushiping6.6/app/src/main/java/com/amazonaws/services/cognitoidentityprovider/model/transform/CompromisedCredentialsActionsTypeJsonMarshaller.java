package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CompromisedCredentialsActionsType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class CompromisedCredentialsActionsTypeJsonMarshaller {

    /* renamed from: a */
    private static CompromisedCredentialsActionsTypeJsonMarshaller f7963a;

    CompromisedCredentialsActionsTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64201a(CompromisedCredentialsActionsType compromisedCredentialsActionsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (compromisedCredentialsActionsType.getEventAction() != null) {
            String eventAction = compromisedCredentialsActionsType.getEventAction();
            awsJsonWriter.mo61786a("EventAction");
            awsJsonWriter.mo61781b(eventAction);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static CompromisedCredentialsActionsTypeJsonMarshaller m64202a() {
        if (f7963a == null) {
            f7963a = new CompromisedCredentialsActionsTypeJsonMarshaller();
        }
        return f7963a;
    }
}
