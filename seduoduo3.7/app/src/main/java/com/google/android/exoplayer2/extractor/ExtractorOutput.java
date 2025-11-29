package com.google.android.exoplayer2.extractor;

/* loaded from: classes.dex */
public interface ExtractorOutput {

    /* renamed from: a */
    public static final ExtractorOutput f15059a = new ExtractorOutput() { // from class: com.google.android.exoplayer2.extractor.ExtractorOutput.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public TrackOutput mo27185a(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public void mo27186a() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public void mo27182a(SeekMap seekMap) {
            throw new UnsupportedOperationException();
        }
    };

    /* renamed from: a */
    TrackOutput mo27185a(int i, int i2);

    /* renamed from: a */
    void mo27186a();

    /* renamed from: a */
    void mo27182a(SeekMap seekMap);
}
