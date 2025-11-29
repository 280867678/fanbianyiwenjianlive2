package com.efs.sdk.base.core.p311f;

import com.efs.sdk.base.core.config.C4153a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p303a.C4122a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.record.AbsRecordLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.f.b */
/* loaded from: classes.dex */
public final class C4183b extends AbsRecordLog {

    /* renamed from: a */
    private String f15444a;

    /* renamed from: b */
    private String f15445b;

    /* renamed from: c */
    private String f15446c;

    /* renamed from: d */
    private String f15447d;

    public C4183b(String str, String str2, String str3) {
        super("wa");
        this.f15444a = str;
        this.f15445b = str2;
        this.f15447d = str3;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS", Locale.CHINA);
        C4122a.m13604a();
        this.f15446c = simpleDateFormat.format(new Date(C4122a.m13600b()));
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final byte[] generate() {
        String generateString = generateString();
        if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
            Log.m13482i("efs.base", generateString);
        }
        return generateString.getBytes();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String generateString() {
        StringBuilder sb = new StringBuilder();
        sb.append("lt=event`");
        sb.append("ev_ct=");
        sb.append(this.f15444a);
        sb.append("`");
        sb.append("ev_ac=");
        sb.append(this.f15445b);
        sb.append("`");
        sb.append("tm=");
        sb.append(this.f15446c);
        sb.append("`");
        sb.append("dn=");
        sb.append(this.f15447d);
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
    public final void insertGlobal(C4153a c4153a) {
        this.dataMap.putAll(c4153a.m13555a());
        this.dataMap.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
    }
}
