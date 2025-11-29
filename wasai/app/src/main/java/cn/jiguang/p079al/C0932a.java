package cn.jiguang.p079al;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.al.a */
/* loaded from: classes.dex */
public class C0932a {

    /* renamed from: a */
    private Context f5247a;

    public C0932a(Context context) {
        this.f5247a = context;
    }

    /* renamed from: a */
    public String m20823a(int i, String str) {
        Uri uri;
        String h;
        String str2 = null;
        try {
            switch (i) {
                case 0:
                    h = C1232d.m19086h("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1zTqeaHqknpahXd0Fww8QTTjy7MHX7/1f2JKNuxQ9omA==");
                    uri = Uri.parse(h);
                    break;
                case 1:
                    h = C1232d.m19086h("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1mRRRjMzvkebo9eb3zqoVhCi2GjcOItUY/+C68T3lxGg==") + str;
                    uri = Uri.parse(h);
                    break;
                case 2:
                    h = C1232d.m19086h("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1FXRr9EgPkoDQnyVgIu2tARnCHNUAAn6DU1ZkzxwPHKA==") + str;
                    uri = Uri.parse(h);
                    break;
                default:
                    uri = null;
                    break;
            }
            Cursor query = this.f5247a.getContentResolver().query(uri, null, null, null, null);
            if (query != null) {
                if (query.moveToNext()) {
                    str2 = query.getString(query.getColumnIndex("value"));
                }
                query.close();
            } else {
                C0972a.m20678b("VivoDB", "return cursor is null,return");
            }
        } catch (Exception e) {
            C0972a.m20675e("VivoDB", "get id error: " + e.getMessage());
        }
        return str2;
    }
}
