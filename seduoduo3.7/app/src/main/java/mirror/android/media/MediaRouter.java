package mirror.android.media;

import android.os.IInterface;
import mirror.RefClass;
import mirror.RefObject;
import mirror.RefStaticObject;

/* loaded from: classes.dex */
public class MediaRouter {
    public static Class<?> TYPE = android.media.MediaRouter.class;
    public static RefStaticObject sStatic;

    /* loaded from: classes.dex */
    public static class Static {
        public static Class<?> TYPE = RefClass.load(Static.class, "android.media.MediaRouter$Static");
        public static RefObject<IInterface> mAudioService;
    }

    /* loaded from: classes.dex */
    public static class StaticKitkat {
        public static Class<?> TYPE = RefClass.load(StaticKitkat.class, "android.media.MediaRouter$Static");
        public static RefObject<IInterface> mMediaRouterService;
    }

    static {
        RefClass.load(MediaRouter.class, android.media.MediaRouter.class);
    }
}
