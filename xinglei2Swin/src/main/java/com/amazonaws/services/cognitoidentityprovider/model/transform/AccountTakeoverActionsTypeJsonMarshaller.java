package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverActionType;
import com.amazonaws.services.cognitoidentityprovider.model.AccountTakeoverActionsType;
import com.amazonaws.util.json.AwsJsonWriter;

class AccountTakeoverActionsTypeJsonMarshaller {
    private static AccountTakeoverActionsTypeJsonMarshaller instance;

    AccountTakeoverActionsTypeJsonMarshaller() {
    }

    public void marshall(AccountTakeoverActionsType accountTakeoverActionsType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (accountTakeoverActionsType.getLowAction() != null) {
            AccountTakeoverActionType lowAction = accountTakeoverActionsType.getLowAction();
            awsJsonWriter.name("LowAction");
            AccountTakeoverActionTypeJsonMarshaller.getInstance().marshall(lowAction, awsJsonWriter);
        }
        if (accountTakeoverActionsType.getMediumAction() != null) {
            lowAction = accountTakeoverActionsType.getMediumAction();
            awsJsonWriter.name("MediumAction");
            AccountTakeoverActionTypeJsonMarshaller.getInstance().marshall(lowAction, awsJsonWriter);
        }
        if (accountTakeoverActionsType.getHighAction() != null) {
            accountTakeoverActionsType = accountTakeoverActionsType.getHighAction();
            awsJsonWriter.name("HighAction");
            AccountTakeoverActionTypeJsonMarshaller.getInstance().marshall(accountTakeoverActionsType, awsJsonWriter);
        }
        awsJsonWriter.endObject();
    }

    public static AccountTakeoverActionsTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new AccountTakeoverActionsTypeJsonMarshaller();
        }
        return instance;
    }
}
