package tencent.p741x4;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import java.util.Arrays;
import java.util.Objects;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableCollection;
import tencent.p092c9.ImmutableList;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.x4.p */
/* loaded from: classes.dex */
public final class AudioCapabilities {

    /* renamed from: c */
    public static final AudioCapabilities f25044c = new AudioCapabilities(new int[]{2}, 8);

    /* renamed from: d */
    public static final AudioCapabilities f25045d = new AudioCapabilities(new int[]{2, 5, 6}, 8);

    /* renamed from: e */
    public static final int[] f25046e = {5, 6, 18, 17, 14, 7, 8};

    /* renamed from: a */
    public final int[] f25047a;

    /* renamed from: b */
    public final int f25048b;

    /* compiled from: AudioCapabilities.java */
    /* renamed from: tencent.x4.p$a */
    /* loaded from: classes.dex */
    public static final class C6704a {
        /* renamed from: a */
        public static int[] m1426a() {
            int[] iArr;
            AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
            AnimatorSetCompat.m2334k(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i = 0;
            boolean z = false;
            for (int i2 : AudioCapabilities.f25046e) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i2).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    Integer valueOf = Integer.valueOf(i2);
                    Objects.requireNonNull(valueOf);
                    int i3 = i + 1;
                    if (objArr.length < i3) {
                        objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i3));
                    } else {
                        if (z) {
                            objArr = (Object[]) objArr.clone();
                        }
                        i++;
                        objArr[i] = valueOf;
                    }
                    z = false;
                    i++;
                    objArr[i] = valueOf;
                }
            }
            Objects.requireNonNull(2);
            int i4 = i + 1;
            if (objArr.length < i4) {
                objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i4));
            } else if (z) {
                objArr = (Object[]) objArr.clone();
            }
            objArr[i] = 2;
            return AnimatorSetCompat.m2311v0(ImmutableList.m9429p(objArr, i + 1));
        }
    }

    public AudioCapabilities(int[] iArr, int i) {
        if (iArr != null) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            this.f25047a = copyOf;
            Arrays.sort(copyOf);
        } else {
            this.f25047a = new int[0];
        }
        this.f25048b = i;
    }

    /* renamed from: a */
    public boolean m1427a(int i) {
        return Arrays.binarySearch(this.f25047a, i) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities pVar = (AudioCapabilities) obj;
        return Arrays.equals(this.f25047a, pVar.f25047a) && this.f25048b == pVar.f25048b;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f25047a) * 31) + this.f25048b;
    }

    public String toString() {
        int i = this.f25048b;
        String arrays = Arrays.toString(this.f25047a);
        StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + 67);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", supportedEncodings=");
        sb.append(arrays);
        sb.append("]");
        return sb.toString();
    }
}
