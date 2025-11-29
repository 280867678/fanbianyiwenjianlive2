package com.p117c.p118a;

import com.googlecode.mp4parser.C7482g;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.p119a.AbstractC3879d;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.c.a.d */
/* loaded from: classes2.dex */
public class C3925d {

    /* renamed from: a */
    static final /* synthetic */ boolean f11582a = !C3925d.class.desiredAssertionStatus();

    /* renamed from: a */
    public static void m57292a(Map<String, AbstractC3879d> map, File file) throws IOException {
        C3927f fVar = new C3927f(new C7482g(new RandomAccessFile(file, "r").getChannel()));
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry<String, AbstractC3879d> entry : map.entrySet()) {
            AbstractC3879d a = C7478m.m45103a(fVar, entry.getKey());
            hashMap.put(C7478m.m45106a(a), entry.getValue());
            hashMap2.put(C7478m.m45106a(a), Long.valueOf(a.mo44136g()));
            if (!(f11582a || a.mo44137f() == entry.getValue().mo44137f())) {
                throw new AssertionError();
            }
        }
        fVar.close();
        FileChannel channel = new RandomAccessFile(file, "rw").getChannel();
        for (String str : hashMap.keySet()) {
            channel.position(((Long) hashMap2.get(str)).longValue());
            ((AbstractC3879d) hashMap.get(str)).mo44141a(channel);
        }
        channel.close();
    }
}
