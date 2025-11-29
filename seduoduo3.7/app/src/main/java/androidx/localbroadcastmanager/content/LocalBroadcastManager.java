package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class LocalBroadcastManager {

    /* renamed from: a */
    public static final Object f4745a = new Object();

    /* renamed from: b */
    public final Context f4746b;

    /* renamed from: c */
    public final HashMap<BroadcastReceiver, ArrayList<ReceiverRecord>> f4747c;

    /* renamed from: d */
    public final ArrayList<BroadcastRecord> f4748d;

    /* renamed from: androidx.localbroadcastmanager.content.LocalBroadcastManager$1 */
    /* loaded from: classes.dex */
    public class HandlerC04821 extends Handler {
        public final /* synthetic */ LocalBroadcastManager this$0;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                this.this$0.m38099a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class BroadcastRecord {

        /* renamed from: a */
        public final Intent f4749a;

        /* renamed from: b */
        public final ArrayList<ReceiverRecord> f4750b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ReceiverRecord {

        /* renamed from: a */
        public final IntentFilter f4751a;

        /* renamed from: b */
        public final BroadcastReceiver f4752b;

        /* renamed from: c */
        public boolean f4753c;

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f4752b);
            sb.append(" filter=");
            sb.append(this.f4751a);
            if (this.f4753c) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    /* renamed from: a */
    public void m38099a() {
        BroadcastRecord[] broadcastRecordArr;
        while (true) {
            synchronized (this.f4747c) {
                int size = this.f4748d.size();
                if (size > 0) {
                    broadcastRecordArr = new BroadcastRecord[size];
                    this.f4748d.toArray(broadcastRecordArr);
                    this.f4748d.clear();
                } else {
                    return;
                }
            }
            for (BroadcastRecord broadcastRecord : broadcastRecordArr) {
                int size2 = broadcastRecord.f4750b.size();
                for (int i = 0; i < size2; i++) {
                    ReceiverRecord receiverRecord = broadcastRecord.f4750b.get(i);
                    if (!receiverRecord.f4753c) {
                        receiverRecord.f4752b.onReceive(this.f4746b, broadcastRecord.f4749a);
                    }
                }
            }
        }
    }
}
