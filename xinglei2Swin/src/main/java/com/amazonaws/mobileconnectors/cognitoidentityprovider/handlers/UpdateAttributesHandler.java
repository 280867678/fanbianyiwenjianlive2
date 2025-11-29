package com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserCodeDeliveryDetails;
import java.util.List;

public interface UpdateAttributesHandler {
    void onFailure(Exception exception);

    void onSuccess(List<CognitoUserCodeDeliveryDetails> list);
}
