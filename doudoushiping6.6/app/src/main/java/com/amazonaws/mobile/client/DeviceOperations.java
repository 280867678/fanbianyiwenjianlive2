package com.amazonaws.mobile.client;

import com.amazonaws.mobile.client.internal.ReturningRunnable;
import com.amazonaws.mobile.client.results.Device;
import com.amazonaws.mobile.client.results.ListDevicesResult;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice;
import com.amazonaws.services.cognitoidentityprovider.AmazonCognitoIdentityProvider;
import com.amazonaws.services.cognitoidentityprovider.model.AttributeType;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceRememberedStatusType;
import com.amazonaws.services.cognitoidentityprovider.model.DeviceType;
import com.amazonaws.services.cognitoidentityprovider.model.ForgetDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateDeviceStatusRequest;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class DeviceOperations {

    /* renamed from: a */
    private final AWSMobileClient f6747a;

    /* renamed from: b */
    private final AmazonCognitoIdentityProvider f6748b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DeviceOperations(AWSMobileClient aWSMobileClient, AmazonCognitoIdentityProvider amazonCognitoIdentityProvider) {
        this.f6747a = aWSMobileClient;
        this.f6748b = amazonCognitoIdentityProvider;
    }

    /* renamed from: a */
    public Device m65488a() throws Exception {
        return m65465c((String) null).m65374c();
    }

    /* renamed from: a */
    public void m65487a(Callback<Device> callback) {
        m65465c((String) null).m65377a(callback);
    }

    /* renamed from: a */
    public Device m65480a(String str) throws Exception {
        return m65465c(str).m65374c();
    }

    /* renamed from: a */
    public void m65479a(String str, Callback<Device> callback) {
        m65465c(str).m65377a(callback);
    }

    /* renamed from: c */
    private ReturningRunnable<Device> m65465c(final String str) {
        return new ReturningRunnable<Device>() { // from class: com.amazonaws.mobile.client.DeviceOperations.1
            /* renamed from: a */
            public Device mo65375b() throws Exception {
                CognitoDevice e = DeviceOperations.this.m65463e(str);
                GetDeviceRequest getDeviceRequest = new GetDeviceRequest();
                getDeviceRequest.setAccessToken(DeviceOperations.this.f6747a.m65532y().m65316a().m65322a());
                getDeviceRequest.setDeviceKey(e.m65301a());
                return DeviceOperations.this.m65483a(DeviceOperations.this.f6748b.mo64375a(getDeviceRequest).getDevice());
            }
        };
    }

    /* renamed from: b */
    public ListDevicesResult m65474b() throws Exception {
        return m65471b((Integer) 60, (String) null).m65374c();
    }

    /* renamed from: b */
    public void m65473b(Callback<ListDevicesResult> callback) {
        m65471b((Integer) 60, (String) null).m65377a(callback);
    }

    /* renamed from: a */
    public ListDevicesResult m65482a(Integer num, String str) throws Exception {
        return m65471b(num, str).m65374c();
    }

    /* renamed from: a */
    public void m65481a(Integer num, String str, Callback<ListDevicesResult> callback) {
        m65471b(num, str).m65377a(callback);
    }

    /* renamed from: b */
    private ReturningRunnable<ListDevicesResult> m65471b(final Integer num, final String str) {
        return new ReturningRunnable<ListDevicesResult>() { // from class: com.amazonaws.mobile.client.DeviceOperations.2
            /* renamed from: a */
            public ListDevicesResult mo65375b() throws Exception {
                ListDevicesRequest listDevicesRequest = new ListDevicesRequest();
                listDevicesRequest.setAccessToken(DeviceOperations.this.f6747a.m65532y().m65316a().m65322a());
                listDevicesRequest.setLimit(num);
                listDevicesRequest.setPaginationToken(str);
                com.amazonaws.services.cognitoidentityprovider.model.ListDevicesResult a = DeviceOperations.this.f6748b.mo64365a(listDevicesRequest);
                ArrayList arrayList = new ArrayList(num.intValue());
                for (DeviceType deviceType : a.getDevices()) {
                    arrayList.add(DeviceOperations.this.m65483a(deviceType));
                }
                return new ListDevicesResult(arrayList, a.getPaginationToken());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Device m65483a(DeviceType deviceType) {
        HashMap hashMap = new HashMap();
        for (AttributeType attributeType : deviceType.getDeviceAttributes()) {
            hashMap.put(attributeType.getName(), attributeType.getValue());
        }
        return new Device(deviceType.getDeviceKey(), hashMap, deviceType.getDeviceCreateDate(), deviceType.getDeviceLastModifiedDate(), deviceType.getDeviceLastAuthenticatedDate());
    }

    /* renamed from: a */
    public void m65476a(boolean z) throws Exception {
        m65468b((String) null, z).m65374c();
    }

    /* renamed from: a */
    public void m65475a(boolean z, Callback<Void> callback) {
        m65468b((String) null, z).m65377a(callback);
    }

    /* renamed from: a */
    public void m65478a(String str, boolean z) throws Exception {
        m65468b(str, z).m65374c();
    }

    /* renamed from: a */
    public void m65477a(String str, boolean z, Callback<Void> callback) {
        m65468b(str, z).m65377a(callback);
    }

    /* renamed from: b */
    private ReturningRunnable<Void> m65468b(final String str, final boolean z) {
        return new ReturningRunnable<Void>() { // from class: com.amazonaws.mobile.client.DeviceOperations.3
            /* renamed from: a */
            public Void mo65375b() throws Exception {
                DeviceOperations.this.f6748b.mo64342a(new UpdateDeviceStatusRequest().withAccessToken(DeviceOperations.this.f6747a.m65532y().m65316a().m65322a()).withDeviceKey(DeviceOperations.this.m65463e(str).m65301a()).withDeviceRememberedStatus(z ? DeviceRememberedStatusType.Remembered : DeviceRememberedStatusType.Not_remembered));
                return null;
            }
        };
    }

    /* renamed from: c */
    public void m65467c() throws Exception {
        m65464d(null).m65374c();
    }

    /* renamed from: c */
    public void m65466c(Callback<Void> callback) {
        m65464d(null).m65377a(callback);
    }

    /* renamed from: b */
    public void m65470b(String str) throws Exception {
        m65464d(str).m65374c();
    }

    /* renamed from: b */
    public void m65469b(String str, Callback<Void> callback) {
        m65464d(str).m65377a(callback);
    }

    /* renamed from: d */
    private ReturningRunnable<Void> m65464d(final String str) {
        return new ReturningRunnable<Void>() { // from class: com.amazonaws.mobile.client.DeviceOperations.4
            /* renamed from: a */
            public Void mo65375b() throws Exception {
                DeviceOperations.this.f6748b.mo64378a(new ForgetDeviceRequest().withAccessToken(DeviceOperations.this.f6747a.m65532y().m65316a().m65322a()).withDeviceKey(DeviceOperations.this.m65463e(str).m65301a()));
                return null;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public CognitoDevice m65463e(String str) {
        if (str == null) {
            str = this.f6747a.f6606m.m65125c().m65161f().m65301a();
        }
        return new CognitoDevice(str, null, null, null, null, this.f6747a.f6606m.m65125c(), this.f6747a.f6608o);
    }
}
