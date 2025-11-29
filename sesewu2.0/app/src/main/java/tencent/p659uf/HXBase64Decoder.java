package tencent.p659uf;

import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import tencent.p583s1.outline;

/* renamed from: tencent.uf.a */
/* loaded from: classes.dex */
public class HXBase64Decoder extends FilterInputStream {

    /* renamed from: c */
    public static final char[] f21378c = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: d */
    public static final int[] f21379d = new int[RecyclerView.AbstractC0155d0.FLAG_IGNORE];

    /* renamed from: a */
    public int f21380a;

    /* renamed from: b */
    public int f21381b;

    static {
        for (int i = 0; i < 64; i++) {
            f21379d[f21378c[i]] = i;
        }
    }

    public HXBase64Decoder(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int read;
        do {
            read = ((FilterInputStream) this).in.read();
            if (read == -1) {
                return -1;
            }
        } while (Character.isWhitespace((char) read));
        int i = this.f21381b + 1;
        this.f21381b = i;
        if (read == 61) {
            return -1;
        }
        int i2 = f21379d[read];
        int i3 = (i - 1) % 4;
        if (i3 == 0) {
            this.f21380a = i2 & 63;
            return read();
        } else if (i3 == 1) {
            int i4 = ((this.f21380a << 2) + (i2 >> 4)) & NeuQuant.maxnetpos;
            this.f21380a = i2 & 15;
            return i4;
        } else if (i3 == 2) {
            int i5 = ((this.f21380a << 4) + (i2 >> 2)) & NeuQuant.maxnetpos;
            this.f21380a = i2 & 3;
            return i5;
        } else if (i3 == 3) {
            return ((this.f21380a << 6) + i2) & NeuQuant.maxnetpos;
        } else {
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (bArr.length >= (i2 + i) - 1) {
            int i3 = 0;
            while (i3 < i2) {
                int read = read();
                if (read == -1 && i3 == 0) {
                    return -1;
                }
                if (read == -1) {
                    break;
                }
                bArr[i + i3] = (byte) read;
                i3++;
            }
            return i3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("The input buffer is too small: ");
        sb.append(i2);
        sb.append(" bytes requested starting at offset ");
        sb.append(i);
        sb.append(" while the buffer  is only ");
        throw new IOException(outline.m3656J(sb, bArr.length, " bytes long."));
    }
}
