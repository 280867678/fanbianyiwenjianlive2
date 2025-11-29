package e.c.a.k;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.GameWebViewActivity;
import e.c.a.i.d;
import e.f.a.d.m;
import e.f.a.d.m0;

/* compiled from: GameJumpUtil.java */
/* loaded from: classes.dex */
public class r {

    /* compiled from: GameJumpUtil.java */
    /* loaded from: classes.dex */
    public static class a extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Dialog f8592a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Context f8593b;

        public a(Dialog dialog, Context context) {
            this.f8592a = dialog;
            this.f8593b = context;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            m.a(this.f8592a);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            m.a(this.f8592a);
            if (!TextUtils.isEmpty(str)) {
                m0.a(str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            m.a(this.f8592a);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            m.a(this.f8592a);
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey("url")) {
                    String string = parseObject.getString("url");
                    if (!TextUtils.isEmpty(string)) {
                        GameWebViewActivity.a(this.f8593b, string);
                    }
                }
            }
        }
    }

    public static void a(Context context, int i2) {
        Dialog a2 = m.a(context);
        m.a(context, a2);
        d.e(i2, new a(a2, context));
    }
}
