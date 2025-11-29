package com.taobao.gcanvas;

import android.app.Activity;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class GCanvasResult<T> {

    /* renamed from: a */
    protected ResultCode f41068a;

    /* renamed from: b */
    protected Object f41069b;

    /* renamed from: c */
    protected String f41070c;

    /* renamed from: d */
    protected AbstractC12103a f41071d;

    /* renamed from: e */
    protected T f41072e;

    /* renamed from: f */
    protected boolean f41073f;

    /* renamed from: g */
    protected int f41074g;

    /* renamed from: h */
    protected Activity f41075h;

    /* loaded from: classes5.dex */
    public enum ResultCode {
        NO_RESULT,
        OK,
        ERROR
    }

    /* renamed from: com.taobao.gcanvas.GCanvasResult$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12103a {
        /* renamed from: a */
        void m31340a(GCanvasResult gCanvasResult, ResultCode resultCode, Object obj);

        /* renamed from: a */
        void m31339a(String str);
    }

    /* renamed from: a */
    public Activity m31364a() {
        return this.f41075h;
    }

    /* renamed from: a */
    public void m31361a(Activity activity) {
        this.f41075h = activity;
    }

    public GCanvasResult() {
        this.f41068a = ResultCode.NO_RESULT;
        this.f41075h = null;
        this.f41070c = "";
    }

    public GCanvasResult(T t) {
        this.f41068a = ResultCode.NO_RESULT;
        this.f41075h = null;
        this.f41072e = t;
        this.f41070c = "";
    }

    public GCanvasResult(String str, AbstractC12103a aVar) {
        this.f41068a = ResultCode.NO_RESULT;
        this.f41075h = null;
        this.f41070c = str;
        this.f41071d = aVar;
    }

    /* renamed from: b */
    public ResultCode m31354b() {
        return this.f41068a;
    }

    /* renamed from: c */
    public Object m31349c() {
        return this.f41069b;
    }

    /* renamed from: d */
    public boolean m31347d() {
        return this.f41073f;
    }

    /* renamed from: e */
    public boolean m31345e() {
        return this.f41074g > 0;
    }

    /* renamed from: f */
    public String m31344f() {
        return this.f41070c;
    }

    /* renamed from: g */
    public T m31343g() {
        return this.f41072e;
    }

    /* renamed from: a */
    public void m31360a(ResultCode resultCode, Object obj) {
        this.f41068a = resultCode;
        this.f41069b = obj;
        m31353b(resultCode, obj);
    }

    /* renamed from: b */
    protected void m31353b(ResultCode resultCode, Object obj) {
        AbstractC12103a aVar = this.f41071d;
        if (aVar != null) {
            aVar.m31340a(this, resultCode, obj);
        }
    }

    /* renamed from: a */
    protected void m31358a(String str) {
        AbstractC12103a aVar = this.f41071d;
        if (aVar != null) {
            aVar.m31339a(str);
        }
    }

    /* renamed from: a */
    public void m31356a(JSONObject jSONObject) {
        m31360a(ResultCode.OK, jSONObject);
    }

    /* renamed from: a */
    public void m31357a(JSONArray jSONArray) {
        m31360a(ResultCode.OK, jSONArray);
    }

    /* renamed from: a */
    public void m31362a(int i) {
        m31360a(ResultCode.OK, Integer.valueOf(i));
    }

    /* renamed from: b */
    public void m31351b(String str) {
        m31360a(ResultCode.OK, str);
    }

    /* renamed from: a */
    public void m31355a(boolean z) {
        m31360a(ResultCode.OK, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public void m31363a(float f) {
        m31360a(ResultCode.OK, Float.valueOf(f));
    }

    /* renamed from: a */
    public void m31359a(Object obj) {
        m31360a(ResultCode.OK, obj);
    }

    /* renamed from: h */
    public void m31342h() {
        m31360a(ResultCode.OK, "");
    }

    /* renamed from: i */
    public void m31341i() {
        m31360a(ResultCode.ERROR, "");
    }

    /* renamed from: b */
    public void m31350b(JSONObject jSONObject) {
        m31360a(ResultCode.ERROR, jSONObject.toString());
    }

    /* renamed from: c */
    public void m31348c(String str) {
        m31360a(ResultCode.ERROR, str);
    }

    /* renamed from: b */
    public void m31352b(Object obj) {
        m31360a(ResultCode.ERROR, obj);
    }

    /* renamed from: d */
    public void m31346d(String str) {
        m31358a(str);
    }
}
