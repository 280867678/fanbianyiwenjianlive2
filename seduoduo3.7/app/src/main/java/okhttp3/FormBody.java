package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;

/* loaded from: classes3.dex */
public final class FormBody extends RequestBody {

    /* renamed from: a */
    public static final MediaType f41499a = MediaType.m3232a("application/x-www-form-urlencoded");

    /* renamed from: b */
    public final List<String> f41500b;

    /* renamed from: c */
    public final List<String> f41501c;

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public final List<String> f41502a;

        /* renamed from: b */
        public final List<String> f41503b;

        /* renamed from: c */
        public final Charset f41504c;

        public Builder() {
            this(null);
        }

        /* renamed from: a */
        public Builder m3315a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f41502a.add(HttpUrl.m3281a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f41504c));
                this.f41503b.add(HttpUrl.m3281a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f41504c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        /* renamed from: b */
        public Builder m3314b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.f41502a.add(HttpUrl.m3281a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f41504c));
                this.f41503b.add(HttpUrl.m3281a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f41504c));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public Builder(Charset charset) {
            this.f41502a = new ArrayList();
            this.f41503b = new ArrayList();
            this.f41504c = charset;
        }

        /* renamed from: a */
        public FormBody m3316a() {
            return new FormBody(this.f41502a, this.f41503b);
        }
    }

    public FormBody(List<String> list, List<String> list2) {
        this.f41500b = Util.m3055a(list);
        this.f41501c = Util.m3055a(list2);
    }

    /* renamed from: a */
    public String m3320a(int i) {
        return this.f41500b.get(i);
    }

    /* renamed from: b */
    public String m3318b(int i) {
        return this.f41501c.get(i);
    }

    /* renamed from: e */
    public int m3317e() {
        return this.f41500b.size();
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public long mo189a() {
        return m3319a((BufferedSink) null, true);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: b */
    public MediaType mo187b() {
        return f41499a;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public void mo188a(BufferedSink bufferedSink) throws IOException {
        m3319a(bufferedSink, false);
    }

    /* renamed from: a */
    public final long m3319a(BufferedSink bufferedSink, boolean z) {
        Buffer buffer;
        if (z) {
            buffer = new Buffer();
        } else {
            buffer = bufferedSink.mo2466k();
        }
        int size = this.f41500b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                buffer.writeByte(38);
            }
            buffer.mo2482b(this.f41500b.get(i));
            buffer.writeByte(61);
            buffer.mo2482b(this.f41501c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long size2 = buffer.size();
        buffer.m2553a();
        return size2;
    }
}
