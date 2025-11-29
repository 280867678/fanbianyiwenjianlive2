package j.a.g;

import android.content.Context;
import android.content.res.AssetManager;
import j.a.i.c;
import j.a.i.d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: SkinAssetsLoader.java */
/* loaded from: classes.dex */
public class a extends e {
    private String c(Context context, String str) {
        String absolutePath = new File(d.b(context), str).getAbsolutePath();
        try {
            AssetManager assets = context.getAssets();
            InputStream open = assets.open(c.SKIN_DEPLOY_PATH + File.separator + str);
            FileOutputStream fileOutputStream = new FileOutputStream(absolutePath);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream.close();
            open.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return absolutePath;
    }

    @Override // j.a.c.AbstractC0345c
    public int a() {
        return 0;
    }

    @Override // j.a.g.e
    protected String b(Context context, String str) {
        return c(context, str);
    }

    @Override // j.a.g.e, j.a.c.AbstractC0345c
    public String d(Context context, String str, int i2) {
        return null;
    }
}
