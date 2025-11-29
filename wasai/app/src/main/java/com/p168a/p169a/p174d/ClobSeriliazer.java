package com.p168a.p169a.p174d;

import com.p168a.p169a.JSONException;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.sql.Clob;
import java.sql.SQLException;

/* renamed from: com.a.a.d.r */
/* loaded from: classes.dex */
public class ClobSeriliazer implements ObjectSerializer {

    /* renamed from: a */
    public static final ClobSeriliazer f7764a = new ClobSeriliazer();

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        try {
            if (obj == null) {
                agVar.m17069g();
                return;
            }
            Reader characterStream = ((Clob) obj).getCharacterStream();
            StringBuilder sb = new StringBuilder();
            try {
                char[] cArr = new char[2048];
                while (true) {
                    int read = characterStream.read(cArr, 0, cArr.length);
                    if (read < 0) {
                        String sb2 = sb.toString();
                        characterStream.close();
                        agVar.m17075b(sb2);
                        return;
                    }
                    sb.append(cArr, 0, read);
                }
            } catch (Exception e) {
                throw new JSONException("read string from reader error", e);
            }
        } catch (SQLException e2) {
            throw new IOException("write clob error", e2);
        }
    }
}
