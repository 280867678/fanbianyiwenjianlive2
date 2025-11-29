package com.efs.sdk.base.core.p307f;

import com.efs.sdk.base.core.config.C4059a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p299a.C4028a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.record.AbsRecordLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.f.b */
/* loaded from: classes.dex */
public final class C4089b extends AbsRecordLog {

    /* renamed from: a */
    private String f15260a;

    /* renamed from: b */
    private String f15261b;

    /* renamed from: c */
    private String f15262c;

    /* renamed from: d */
    private String f15263d;

    public C4089b(String str, String str2, String str3) {
        super("wa");
        this.f15260a = str;
        this.f15261b = str2;
        this.f15263d = str3;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS", Locale.CHINA);
        C4028a.m17721a();
        this.f15262c = simpleDateFormat.format(new Date(C4028a.m17724b()));
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final byte[] generate() {
        String generateString = generateString();
        if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
            Log.m17864i("efs.base", generateString);
        }
        return generateString.getBytes();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String generateString() {
        StringBuilder sb = new StringBuilder();
        sb.append("lt=event`");
        sb.append("ev_ct=");
        sb.append(this.f15260a);
        sb.append("`");
        sb.append("ev_ac=");
        sb.append(this.f15261b);
        sb.append("`");
        sb.append("tm=");
        sb.append(this.f15262c);
        sb.append("`");
        sb.append("dn=");
        sb.append(this.f15263d);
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
    public final void insertGlobal(C4059a c4059a) {
        this.dataMap.putAll(c4059a.mo14461a());
        this.dataMap.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
    }
}
