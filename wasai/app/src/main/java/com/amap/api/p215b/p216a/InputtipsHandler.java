package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p215b.p219d.C2384a;
import com.amap.api.p215b.p219d.LatLonPoint;
import com.amap.api.p215b.p222g.InputtipsQuery;
import com.amap.api.p215b.p222g.Tip;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.b.a.cp */
/* loaded from: classes.dex */
public class InputtipsHandler extends BasicLBSRestHandler<InputtipsQuery, ArrayList<Tip>> {
    public InputtipsHandler(Context context, InputtipsQuery bVar) {
        super(context, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public ArrayList<Tip> mo13272a(String str) throws C2384a {
        try {
            return JSONHelper.m13298e(new JSONObject(str));
        } catch (JSONException e) {
            C2325co.m13318a(e, "InputtipsHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2290bm
    /* renamed from: d_ */
    public String mo13213d_() {
        return C2324cn.m13323a() + "/assistant/inputtips?";
    }

    @Override // com.amap.api.p215b.p216a.BasicLBSRestHandler
    /* renamed from: g */
    protected String mo13246g() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("output=json");
        String c = m13250c(((InputtipsQuery) this.f10946a).m12983a());
        if (!TextUtils.isEmpty(c)) {
            stringBuffer.append("&keywords=");
            stringBuffer.append(c);
        }
        String b = ((InputtipsQuery) this.f10946a).m12981b();
        if (!JSONHelper.m13304c(b)) {
            String c2 = m13250c(b);
            stringBuffer.append("&city=");
            stringBuffer.append(c2);
        }
        String c3 = ((InputtipsQuery) this.f10946a).m12980c();
        if (!JSONHelper.m13304c(c3)) {
            String c4 = m13250c(c3);
            stringBuffer.append("&type=");
            stringBuffer.append(c4);
        }
        if (((InputtipsQuery) this.f10946a).m12979d()) {
            stringBuffer.append("&citylimit=true");
        } else {
            stringBuffer.append("&citylimit=false");
        }
        LatLonPoint e = ((InputtipsQuery) this.f10946a).m12978e();
        if (e != null) {
            stringBuffer.append("&location=");
            stringBuffer.append(e.m13040a());
            stringBuffer.append(",");
            stringBuffer.append(e.m13039b());
        }
        stringBuffer.append("&key=");
        stringBuffer.append(C2344j.m13229f(this.f10949d));
        return stringBuffer.toString();
    }
}
