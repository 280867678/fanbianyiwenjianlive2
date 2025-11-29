package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DeviceConfigurationType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class DeviceConfigurationTypeJsonMarshaller {

    /* renamed from: a */
    private static DeviceConfigurationTypeJsonMarshaller f7990a;

    DeviceConfigurationTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64122a(DeviceConfigurationType deviceConfigurationType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (deviceConfigurationType.getChallengeRequiredOnNewDevice() != null) {
            Boolean challengeRequiredOnNewDevice = deviceConfigurationType.getChallengeRequiredOnNewDevice();
            awsJsonWriter.mo61786a("ChallengeRequiredOnNewDevice");
            awsJsonWriter.mo61783a(challengeRequiredOnNewDevice.booleanValue());
        }
        if (deviceConfigurationType.getDeviceOnlyRememberedOnUserPrompt() != null) {
            Boolean deviceOnlyRememberedOnUserPrompt = deviceConfigurationType.getDeviceOnlyRememberedOnUserPrompt();
            awsJsonWriter.mo61786a("DeviceOnlyRememberedOnUserPrompt");
            awsJsonWriter.mo61783a(deviceOnlyRememberedOnUserPrompt.booleanValue());
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static DeviceConfigurationTypeJsonMarshaller m64123a() {
        if (f7990a == null) {
            f7990a = new DeviceConfigurationTypeJsonMarshaller();
        }
        return f7990a;
    }
}
