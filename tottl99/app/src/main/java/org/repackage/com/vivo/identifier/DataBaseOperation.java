package org.repackage.com.vivo.identifier;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* loaded from: classes2.dex */
public class DataBaseOperation {

    /* renamed from: a */
    private static final String f28025a = "VMS_IDLG_SDK_DB";

    /* renamed from: b */
    private static final String f28026b = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* renamed from: c */
    private static final String f28027c = "value";

    /* renamed from: d */
    private static final String f28028d = "OAID";

    /* renamed from: e */
    private static final String f28029e = "AAID";

    /* renamed from: f */
    private static final String f28030f = "VAID";

    /* renamed from: g */
    private static final String f28031g = "OAIDSTATUS";

    /* renamed from: h */
    private static final int f28032h = 0;

    /* renamed from: i */
    private static final int f28033i = 1;

    /* renamed from: j */
    private static final int f28034j = 2;

    /* renamed from: k */
    private static final int f28035k = 4;

    /* renamed from: l */
    private Context f28036l;

    public DataBaseOperation(Context context) {
        this.f28036l = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo26506a(int i, String str) {
        String str2;
        Uri parse;
        Cursor query;
        StringBuilder sb;
        String str3;
        String str4 = null;
        if (i != 0) {
            if (i == 1) {
                sb = new StringBuilder();
                str3 = "content://com.vivo.vms.IdProvider/IdentifierId/VAID_";
            } else if (i == 2) {
                sb = new StringBuilder();
                str3 = "content://com.vivo.vms.IdProvider/IdentifierId/AAID_";
            } else if (i != 4) {
                parse = null;
                query = this.f28036l.getContentResolver().query(parse, null, null, null, null);
                if (query == null) {
                    if (query.moveToNext()) {
                        str4 = query.getString(query.getColumnIndex(f28027c));
                    }
                    query.close();
                } else {
                    Log.d(f28025a, "return cursor is null,return");
                }
                return str4;
            } else {
                str2 = "content://com.vivo.vms.IdProvider/IdentifierId/OAIDSTATUS";
            }
            sb.append(str3);
            sb.append(str);
            str2 = sb.toString();
        } else {
            str2 = "content://com.vivo.vms.IdProvider/IdentifierId/OAID";
        }
        parse = Uri.parse(str2);
        query = this.f28036l.getContentResolver().query(parse, null, null, null, null);
        if (query == null) {
        }
        return str4;
    }
}
