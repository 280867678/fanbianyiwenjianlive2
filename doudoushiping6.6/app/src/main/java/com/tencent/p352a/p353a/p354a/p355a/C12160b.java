package com.tencent.p352a.p353a.p354a.p355a;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: com.tencent.a.a.a.a.b */
/* loaded from: classes5.dex */
final class C12160b extends AbstractC12164f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C12160b(Context context) {
        super(context);
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: a */
    protected final void mo31146a(String str) {
        synchronized (this) {
            Log.i("MID", "write mid to InternalStorage");
            C12159a.m31152d(Environment.getExternalStorageDirectory() + "/" + C12166h.m31132f("6X8Y4XdM2Vhvn0I="));
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(Environment.getExternalStorageDirectory(), C12166h.m31132f("6X8Y4XdM2Vhvn0KfzcEatGnWaNU="))));
                bufferedWriter.write(C12166h.m31132f("4kU71lN96TJUomD1vOU9lgj9Tw==") + C16737c.f52602r + str);
                bufferedWriter.write("\n");
                bufferedWriter.close();
            } catch (Exception e) {
                Log.w("MID", e);
            }
        }
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: a */
    protected final boolean mo31148a() {
        return C12166h.m31138a(this.f41248a, "android.permission.WRITE_EXTERNAL_STORAGE") && Environment.getExternalStorageState().equals("mounted");
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: b */
    protected final String mo31145b() {
        String str;
        synchronized (this) {
            Log.i("MID", "read mid from InternalStorage");
            try {
                for (String str2 : C12159a.m31153a(new File(Environment.getExternalStorageDirectory(), C12166h.m31132f("6X8Y4XdM2Vhvn0KfzcEatGnWaNU=")))) {
                    String[] split = str2.split(C16737c.f52602r);
                    if (split.length == 2 && split[0].equals(C12166h.m31132f("4kU71lN96TJUomD1vOU9lgj9Tw=="))) {
                        Log.i("MID", "read mid from InternalStorage:" + split[1]);
                        str = split[1];
                        break;
                    }
                }
            } catch (IOException e) {
                Log.w("MID", e);
            }
            str = null;
        }
        return str;
    }
}
