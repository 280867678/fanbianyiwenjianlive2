package cn.jiguang.p073af;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.af.a */
/* loaded from: classes.dex */
public class C0920a {

    /* renamed from: a */
    private Context f5216a;

    /* renamed from: b */
    private String f5217b;

    public C0920a(Context context) {
        this.f5217b = "";
        this.f5216a = context;
        this.f5217b = C1232d.m19086h("SyfFpc71r1BITMlIo0m1Vt2cR3sdiPGnMd0WMSsF4yU8+J95KN/jHVtZShu2ONYO");
    }

    /* renamed from: a */
    public String m20853a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = null;
        try {
            Cursor query = this.f5216a.getContentResolver().query(Uri.parse(this.f5217b), null, null, new String[]{str}, null);
            if (query != null) {
                if (query.moveToNext()) {
                    str2 = query.getString(query.getColumnIndex("value"));
                }
                query.close();
            } else {
                C0972a.m20678b("MeizuDB", "return cursor is null,return");
            }
        } catch (Exception e) {
            C0972a.m20675e("MeizuDB", "getId error: " + e.getMessage());
        }
        return str2;
    }
}
