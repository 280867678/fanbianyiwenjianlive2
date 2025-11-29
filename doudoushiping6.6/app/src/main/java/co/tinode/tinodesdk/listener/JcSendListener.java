package co.tinode.tinodesdk.listener;

/* loaded from: classes3.dex */
public interface JcSendListener {
    void onMsgSendFail(long j, String str);

    void onMsgSended(long j);

    void onMsgSending(long j);

    void onMsgStore(long j);
}
