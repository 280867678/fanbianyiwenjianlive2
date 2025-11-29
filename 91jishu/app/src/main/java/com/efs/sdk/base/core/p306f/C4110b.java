package com.efs.sdk.base.core.p306f;

import com.efs.sdk.base.core.config.C4080a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p298a.C4049a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.record.AbsRecordLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.f.b */
/* loaded from: classes.dex */
public final class C4110b extends AbsRecordLog {

    /* renamed from: a */
    private String f15271a;

    /* renamed from: b */
    private String f15272b;

    /* renamed from: c */
    private String f15273c;

    /* renamed from: d */
    private String f15274d;

    public C4110b(String str, String str2, String str3) {
        super("wa");
        this.f15271a = str;
        this.f15272b = str2;
        this.f15274d = str3;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS", Locale.CHINA);
        C4049a.m12693a();
        this.f15273c = simpleDateFormat.format(new Date(C4049a.m12689b()));
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final byte[] generate() {
        String generateString = generateString();
        if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
            Log.m12571i("efs.base", generateString);
        }
        return generateString.getBytes();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String generateString() {
        StringBuilder sb = new StringBuilder();
        sb.append("lt=event`");
        sb.append("ev_ct=");
        sb.append(this.f15271a);
        sb.append("`");
        sb.append("ev_ac=");
        sb.append(this.f15272b);
        sb.append("`");
        sb.append("tm=");
        sb.append(this.f15273c);
        sb.append("`");
        sb.append("dn=");
        sb.append(this.f15274d);
        sb.append("`");
        for (Map.Entry<String, Object> entry : this.dataMap.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
            sb.append("`");
        }
        return sb.subSequence(0, sb.length() - 1).toString();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String getLinkId() {
        return "";
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String getLinkKey() {
        return "";
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final void insertGlobal(C4080a c4080a) {
        this.dataMap.putAll(c4080a.m12644a());
        this.dataMap.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
    }
}
