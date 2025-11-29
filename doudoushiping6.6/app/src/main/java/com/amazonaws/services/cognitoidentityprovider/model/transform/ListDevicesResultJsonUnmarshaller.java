package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class ListDevicesResultJsonUnmarshaller implements Unmarshaller<ListDevicesResult, JsonUnmarshallerContext> {

    /* renamed from: a */
    private static ListDevicesResultJsonUnmarshaller f8026a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ListDevicesResult mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListDevicesResult listDevicesResult = new ListDevicesResult();
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        a.mo61801c();
        while (a.mo61798f()) {
            String g = a.mo61797g();
            if (g.equals("Devices")) {
                listDevicesResult.setDevices(new ListUnmarshaller(DeviceTypeJsonUnmarshaller.m64113a()).mo62018a(jsonUnmarshallerContext));
            } else if (g.equals("PaginationToken")) {
                listDevicesResult.setPaginationToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.m62058a().mo62018a(jsonUnmarshallerContext));
            } else {
                a.mo61794j();
            }
        }
        a.mo61800d();
        return listDevicesResult;
    }

    /* renamed from: a */
    public static ListDevicesResultJsonUnmarshaller m64037a() {
        if (f8026a == null) {
            f8026a = new ListDevicesResultJsonUnmarshaller();
        }
        return f8026a;
    }
}
