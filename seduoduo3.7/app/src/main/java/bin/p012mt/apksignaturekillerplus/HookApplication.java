package bin.p012mt.apksignaturekillerplus;

import android.content.Context;
import com.fanchen.imovie.IMovieAppliction;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.ZipFile;

/* renamed from: bin.mt.apksignaturekillerplus.HookApplication */
/* loaded from: classes.dex */
public class HookApplication extends IMovieAppliction {
    @Override // com.fanchen.imovie.AbstractMovieApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        try {
            File file = new File(context.getCacheDir(), "hook");
            File file2 = new File(file, "opt");
            File file3 = new File(file, "classes.dex");
            file2.mkdirs();
            ZipFile zipFile = new ZipFile(context.getPackageResourcePath());
            InputStream inputStream = zipFile.getInputStream(zipFile.getEntry("mthook/hook.dex"));
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream.close();
            zipFile.close();
            new DexClassLoader(file3.getPath(), file2.getPath(), context.getApplicationInfo().nativeLibraryDir, ClassLoader.getSystemClassLoader()).loadClass("cc.binmt.signature.Hook").getMethod("bind", Context.class).invoke(null, context);
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.attachBaseContext(context);
    }
}
