package com.tencent.qmsp.sdk.p046g.p055i;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.qmsp.sdk.base.C3503c;

/* renamed from: com.tencent.qmsp.sdk.g.i.a */
/* loaded from: classes2.dex */
public class C3630a {

    /* renamed from: a */
    public Context f10724a;

    public C3630a(Context context) {
        this.f10724a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m12011a(int i, String str) {
        Uri uri;
        Cursor query;
        String str2;
        StringBuilder sb;
        String str3;
        String str4 = null;
        if (i != 0) {
            if (i == 1) {
                sb = new StringBuilder();
                str3 = "content://com.vivo.vms.IdProvider/IdentifierId/VAID_";
            } else if (i != 2) {
                uri = null;
                query = this.f10724a.getContentResolver().query(uri, null, null, null, null);
                if (query != null) {
                    C3503c.m12335b("return cursor is null,return");
                } else {
                    if (query.moveToNext()) {
                        str4 = query.getString(query.getColumnIndex(LitePalParser.ATTR_VALUE));
                    }
                    query.close();
                }
                return str4;
            } else {
                sb = new StringBuilder();
                str3 = "content://com.vivo.vms.IdProvider/IdentifierId/AAID_";
            }
            sb.append(str3);
            sb.append(str);
            str2 = sb.toString();
        } else {
            str2 = "content://com.vivo.vms.IdProvider/IdentifierId/OAID";
        }
        uri = Uri.parse(str2);
        query = this.f10724a.getContentResolver().query(uri, null, null, null, null);
        if (query != null) {
        }
        return str4;
    }
}
