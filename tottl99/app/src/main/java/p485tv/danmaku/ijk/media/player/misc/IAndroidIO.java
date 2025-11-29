package p485tv.danmaku.ijk.media.player.misc;

/* renamed from: tv.danmaku.ijk.media.player.misc.IAndroidIO */
/* loaded from: classes2.dex */
public interface IAndroidIO {
    int close();

    int open(String str);

    int read(byte[] bArr, int i);

    long seek(long j, int i);
}
