package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.AdminListDevicesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class AdminListDevicesResultJsonUnmarshaller implements Unmarshaller<AdminListDevicesResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static AdminListDevicesResultJsonUnmarshaller f7935a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AdminListDevicesResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AdminListDevicesResult adminListDevicesResult = new AdminListDevicesResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Devices")) {
                adminListDevicesResult.setDevices(new ListUnmarshaller(DeviceTypeJsonUnmarshaller.m64113a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("PaginationToken")) {
                adminListDevicesResult.setPaginationToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return adminListDevicesResult;
    }

    /* renamed from: a */
    public static AdminListDevicesResultJsonUnmarshaller m64272a() {
        if (f7935a == null) {
            f7935a = new AdminListDevicesResultJsonUnmarshaller();
        }
        return f7935a;
    }
}
