package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.p117c.p118a.C3928g;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.b.g.a.m */
/* loaded from: classes4.dex */
public class C7406m {

    /* renamed from: a */
    protected static Logger f24703a = Logger.getLogger(C7406m.class.getName());

    /* renamed from: b */
    protected static Map<Integer, Map<Integer, Class<? extends AbstractC7395b>>> f24704b = new HashMap();

    static {
        HashSet<Class<? extends AbstractC7395b>> hashSet = new HashSet();
        hashSet.add(C7399f.class);
        hashSet.add(C7408o.class);
        hashSet.add(AbstractC7395b.class);
        hashSet.add(C7402i.class);
        hashSet.add(AbstractC7405l.class);
        hashSet.add(C7407n.class);
        hashSet.add(C7392a.class);
        hashSet.add(C7403j.class);
        hashSet.add(C7401h.class);
        hashSet.add(C7398e.class);
        for (Class<? extends AbstractC7395b> cls : hashSet) {
            AbstractC7400g gVar = (AbstractC7400g) cls.getAnnotation(AbstractC7400g.class);
            int[] a = gVar.m45378a();
            int b = gVar.m45377b();
            Map<Integer, Class<? extends AbstractC7395b>> map = f24704b.get(Integer.valueOf(b));
            if (map == null) {
                map = new HashMap<>();
            }
            for (int i : a) {
                map.put(Integer.valueOf(i), cls);
            }
            f24704b.put(Integer.valueOf(b), map);
        }
    }

    /* renamed from: a */
    public static AbstractC7395b m45348a(int i, ByteBuffer byteBuffer) throws IOException {
        AbstractC7395b bVar;
        int f = C3928g.m57276f(byteBuffer);
        Map<Integer, Class<? extends AbstractC7395b>> map = f24704b.get(Integer.valueOf(i));
        if (map == null) {
            map = f24704b.get(-1);
        }
        Class<? extends AbstractC7395b> cls = map.get(Integer.valueOf(f));
        if (cls == null || cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            Logger logger = f24703a;
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(f) + " found: " + cls);
            bVar = new C7409p();
        } else {
            try {
                bVar = cls.newInstance();
            } catch (Exception e) {
                Logger logger2 = f24703a;
                Level level = Level.SEVERE;
                logger2.log(level, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + f, (Throwable) e);
                throw new RuntimeException(e);
            }
        }
        bVar.m45409a(f, byteBuffer);
        return bVar;
    }
}
