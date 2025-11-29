package com.kwai.sodler.lib.kwai;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import com.kwad.sdk.utils.o;
import com.kwai.sodler.lib.ext.PluginError;
import com.kwai.sodler.lib.h;
import com.kwai.sodler.lib.kwai.kwai.b;
import java.io.File;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class a extends h {
    private b g;
    private Resources h;

    public a(String str) {
        super(str);
    }

    private b a(File file, File file2) {
        if (Build.VERSION.SDK_INT < 26) {
            if (!file.canRead()) {
                file.setReadable(true);
            }
            if (!file.canWrite()) {
                file.setWritable(true);
            }
            if (!file.canRead() || !file.canWrite()) {
                file = null;
            }
        }
        return new b(com.kwai.sodler.lib.kwai.kwai.a.f4014a, file2.getAbsolutePath(), file, this.f3969a.getAbsolutePath(), this.f.k, this.f.j);
    }

    private File a(File file) {
        File file2 = new File(file.getParentFile(), this.c.c());
        o.i(file2);
        return file2;
    }

    public final b a() {
        return this.g;
    }

    @Override // com.kwai.sodler.lib.h, com.kwai.sodler.lib.g, com.kwai.sodler.lib.a.a
    public final void a(Context context, String str) {
        super.a(context, str);
        File file = new File(str);
        try {
            this.g = a(a(file), file);
            try {
                this.h = com.kwai.sodler.lib.kwai.a.a.a(context, context.getResources(), str);
                StringBuilder sb = new StringBuilder("Install plugin mClassLoader: ");
                sb.append(this.g);
                sb.append(", mResources: ");
                sb.append(this.h);
            } catch (Exception e) {
                Log.getStackTraceString(e);
                throw new PluginError.LoadError(e, 4006);
            }
        } catch (IOException e2) {
            throw new PluginError.LoadError(e2, 4002);
        }
    }

    public final Resources b() {
        return this.h;
    }
}
