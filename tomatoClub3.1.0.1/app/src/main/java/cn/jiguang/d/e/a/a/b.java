package cn.jiguang.d.e.a.a;

import cn.jiguang.api.utils.OutputDataUtil;
import cn.jiguang.d.h.a.a;
import cn.jiguang.e.c;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b {
    public static byte[] a(int i, long j, byte[] bArr) {
        OutputDataUtil outputDataUtil = new OutputDataUtil(20480);
        outputDataUtil.writeByteArray(bArr);
        outputDataUtil.writeU32At(i, 12);
        if (j != 0) {
            outputDataUtil.writeU64At(j, 16);
        }
        return outputDataUtil.toByteArray();
    }

    public static byte[] a(long j, int i, long j2, String str, long[] jArr) {
        OutputDataUtil outputDataUtil = new OutputDataUtil(20480);
        outputDataUtil.writeU16(0);
        outputDataUtil.writeU8(0);
        outputDataUtil.writeU8(30);
        outputDataUtil.writeU64(j);
        outputDataUtil.writeU32(i);
        outputDataUtil.writeU64(j2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", str);
            JSONArray jSONArray = new JSONArray();
            if (jArr != null) {
                jSONArray.put(j2);
                for (long j3 : jArr) {
                    jSONArray.put(j3);
                }
            }
            jSONObject.put("uids", jSONArray);
            outputDataUtil.writeByteArrayincludeLength(jSONObject.toString().getBytes());
            outputDataUtil.writeU16At(outputDataUtil.current(), 0);
            return outputDataUtil.toByteArray();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] a(byte[] bArr, int i) {
        byte[] a = a.a(bArr, i);
        if (a != null && a.length > 0) {
            return a;
        }
        c.c("CorePackage", "totalRegBuf length :0");
        return null;
    }

    public static byte[] b(long j, int i, long j2, String str, long[] jArr) {
        OutputDataUtil outputDataUtil = new OutputDataUtil(20480);
        outputDataUtil.writeU16(0);
        outputDataUtil.writeU8(0);
        outputDataUtil.writeU8(32);
        outputDataUtil.writeU64(j);
        outputDataUtil.writeU32(i);
        outputDataUtil.writeU64(j2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", str);
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 <= 0; i2++) {
                jSONArray.put(jArr[0]);
            }
            jSONObject.put("uids", jSONArray);
            outputDataUtil.writeByteArrayincludeLength(jSONObject.toString().getBytes());
            outputDataUtil.writeU16At(outputDataUtil.current(), 0);
            return outputDataUtil.toByteArray();
        } catch (Throwable unused) {
            return null;
        }
    }
}
