package tencent.p438nb;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import tencent.p332jt.AbstractC2797k0;
import tencent.p500pb.HttpProgressOnNextListener;

/* compiled from: HttpDownManager.java */
/* renamed from: tencent.nb.d */
/* loaded from: classes.dex */
public class C3429d {

    /* renamed from: d */
    public static volatile C3429d f14772d;

    /* renamed from: a */
    public Set<DownInfo> f14773a = new HashSet();

    /* renamed from: b */
    public HashMap<String, C3430f> f14774b = new HashMap<>();

    /* renamed from: c */
    public HashMap<String, HttpProgressOnNextListener<DownInfo>> f14775c = new HashMap<>();

    /* renamed from: a */
    public static void m6785a(C3429d dVar, AbstractC2797k0 k0Var, File file, DownInfo aVar) {
        Objects.requireNonNull(dVar);
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            Log.e("TAG", "文件创建失败");
        }
        long j = aVar.f14758e;
        if (j == 0) {
            j = k0Var.mo5349s();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
        FileChannel channel = randomAccessFile.getChannel();
        FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
        long j2 = aVar.f14759f;
        MappedByteBuffer map = channel.map(mapMode, j2, j - j2);
        byte[] bArr = new byte[RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST];
        while (true) {
            int read = k0Var.m7632q().read(bArr);
            if (read != -1) {
                map.put(bArr, 0, read);
            } else {
                k0Var.m7632q().close();
                channel.close();
                randomAccessFile.close();
                return;
            }
        }
    }

    /* renamed from: b */
    public static C3429d m6784b() {
        if (f14772d == null) {
            synchronized (C3429d.class) {
                if (f14772d == null) {
                    f14772d = new C3429d();
                }
            }
        }
        return f14772d;
    }
}
