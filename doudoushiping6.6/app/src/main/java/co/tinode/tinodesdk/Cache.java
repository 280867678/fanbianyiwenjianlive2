package co.tinode.tinodesdk;

import android.os.Build;
import android.util.Log;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.PrivateType;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.BaseDb;
import java.util.Locale;

/* loaded from: classes3.dex */
public class Cache {
    private static final String API_KEY = "AQAAAAABAAAoeOI7tA3HsYvdzDhYhZJy";
    private static final String TAG = "co.tinode.tinodesdk.Cache";
    private static Tinode sTinode = null;
    private static int sUniqueCounter = 100;

    public static String getHostName() {
        return JCCoreInterface.getWebSocket();
    }

    public static Tinode getTinode() {
        if (sTinode == null) {
            Log.d(TAG, "Tinode instantiated");
            sTinode = new Tinode("Tindroid/" + JCCoreApplication.getAppVersion(), API_KEY, BaseDb.getInstance().getStore(), null);
            sTinode.setOsString(Build.VERSION.RELEASE);
            sTinode.setDefaultTypeOfMetaPacket(VxCard.class, PrivateType.class);
            sTinode.setMeTypeOfMetaPacket(VxCard.class);
            sTinode.setFndTypeOfMetaPacket(VxCard.class);
            sTinode.setLanguage(Locale.getDefault().toString());
            sTinode.setAutologin(true);
            JCCoreApplication.retainTinodeCache(sTinode);
        }
        return sTinode;
    }

    public static void invalidate() {
        Tinode tinode = sTinode;
        if (tinode != null) {
            tinode.logout();
            sTinode = null;
        }
    }

    public static synchronized int getUniqueCounter() {
        int i;
        synchronized (Cache.class) {
            i = sUniqueCounter + 1;
            sUniqueCounter = i;
        }
        return i;
    }

    public static PromisedReply<ServerMessage> attachMeTopic(Topic.JcTopicListener jcTopicListener) throws Exception {
        Tinode tinode = getTinode();
        MeTopic meTopic = tinode.getMeTopic();
        if (meTopic == null) {
            meTopic = new MeTopic(tinode, jcTopicListener);
        } else if (jcTopicListener != null) {
            meTopic.setListener(jcTopicListener);
        }
        if (!meTopic.isAttached()) {
            return meTopic.subscribe(null, meTopic.getMetaGetBuilder().withGetDesc().withGetSub().build());
        }
        return new PromisedReply<>((ServerMessage) null);
    }
}
