package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.base.Splitter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class SefReader {

    /* renamed from: a */
    public static final Splitter f15514a = Splitter.m18990a(':');

    /* renamed from: b */
    public static final Splitter f15515b = Splitter.m18990a('*');

    /* renamed from: c */
    public final List<DataReference> f15516c = new ArrayList();

    /* renamed from: d */
    public int f15517d = 0;

    /* renamed from: e */
    public int f15518e;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DataReference {

        /* renamed from: a */
        public final int f15519a;

        /* renamed from: b */
        public final long f15520b;

        /* renamed from: c */
        public final int f15521c;

        public DataReference(int i, long j, int i2) {
            this.f15519a = i;
            this.f15520b = j;
            this.f15521c = i2;
        }
    }

    /* renamed from: a */
    public void m28993a() {
        this.f15516c.clear();
        this.f15517d = 0;
    }

    /* renamed from: b */
    public final void m28987b(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long length = extractorInput.getLength();
        int i = (this.f15518e - 12) - 8;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        extractorInput.readFully(parsableByteArray.m25506c(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            parsableByteArray.m25497g(2);
            short o = parsableByteArray.m25489o();
            if (o == 2192 || o == 2816 || o == 2817 || o == 2819 || o == 2820) {
                this.f15516c.add(new DataReference(o, (length - this.f15518e) - parsableByteArray.m25491m(), parsableByteArray.m25491m()));
            } else {
                parsableByteArray.m25497g(8);
            }
        }
        if (this.f15516c.isEmpty()) {
            positionHolder.f15088a = 0L;
            return;
        }
        this.f15517d = 3;
        positionHolder.f15088a = this.f15516c.get(0).f15520b;
    }

    /* renamed from: a */
    public int m28991a(ExtractorInput extractorInput, PositionHolder positionHolder, List<Metadata.Entry> list) throws IOException {
        int i = this.f15517d;
        long j = 0;
        if (i == 0) {
            long length = extractorInput.getLength();
            if (length != -1 && length >= 8) {
                j = length - 8;
            }
            positionHolder.f15088a = j;
            this.f15517d = 1;
        } else if (i == 1) {
            m28992a(extractorInput, positionHolder);
        } else if (i == 2) {
            m28987b(extractorInput, positionHolder);
        } else if (i == 3) {
            m28990a(extractorInput, list);
            positionHolder.f15088a = 0L;
        } else {
            throw new IllegalStateException();
        }
        return 1;
    }

    /* renamed from: a */
    public final void m28992a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        extractorInput.readFully(parsableByteArray.m25506c(), 0, 8);
        this.f15518e = parsableByteArray.m25491m() + 8;
        if (parsableByteArray.m25494j() != 1397048916) {
            positionHolder.f15088a = 0L;
            return;
        }
        positionHolder.f15088a = extractorInput.getPosition() - (this.f15518e - 12);
        this.f15517d = 2;
    }

    /* renamed from: a */
    public final void m28990a(ExtractorInput extractorInput, List<Metadata.Entry> list) throws IOException {
        long position = extractorInput.getPosition();
        int length = (int) ((extractorInput.getLength() - extractorInput.getPosition()) - this.f15518e);
        ParsableByteArray parsableByteArray = new ParsableByteArray(length);
        extractorInput.readFully(parsableByteArray.m25506c(), 0, length);
        for (int i = 0; i < this.f15516c.size(); i++) {
            DataReference dataReference = this.f15516c.get(i);
            parsableByteArray.m25499f((int) (dataReference.f15520b - position));
            parsableByteArray.m25497g(4);
            int m = parsableByteArray.m25491m();
            int a = m28988a(parsableByteArray.m25505c(m));
            int i2 = dataReference.f15521c - (m + 8);
            if (a == 2192) {
                list.add(m28989a(parsableByteArray, i2));
            } else if (!(a == 2816 || a == 2817 || a == 2819 || a == 2820)) {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: a */
    public static SlowMotionData m28989a(ParsableByteArray parsableByteArray, int i) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List<String> b = f15515b.m18979b((CharSequence) parsableByteArray.m25505c(i));
        for (int i2 = 0; i2 < b.size(); i2++) {
            List<String> b2 = f15514a.m18979b((CharSequence) b.get(i2));
            if (b2.size() == 3) {
                try {
                    arrayList.add(new SlowMotionData.Segment(Long.parseLong(b2.get(0)), Long.parseLong(b2.get(1)), 1 << (Integer.parseInt(b2.get(2)) - 1)));
                } catch (NumberFormatException e) {
                    throw new ParserException(e);
                }
            } else {
                throw new ParserException();
            }
        }
        return new SlowMotionData(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static int m28988a(String str) throws ParserException {
        char c;
        switch (str.hashCode()) {
            case -1711564334:
                if (str.equals("SlowMotion_Data")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1332107749:
                if (str.equals("Super_SlowMotion_Edit_Data")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1251387154:
                if (str.equals("Super_SlowMotion_Data")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -830665521:
                if (str.equals("Super_SlowMotion_Deflickering_On")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1760745220:
                if (str.equals("Super_SlowMotion_BGM")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 2192;
        }
        if (c == 1) {
            return 2816;
        }
        if (c == 2) {
            return 2817;
        }
        if (c == 3) {
            return 2819;
        }
        if (c == 4) {
            return 2820;
        }
        throw new ParserException("Invalid SEF name");
    }
}
