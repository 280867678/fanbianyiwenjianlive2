package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.List;
import okio.BufferedSource;

/* loaded from: classes6.dex */
public interface z70 {
    public static final z70 OooO00o = new OooO00o();

    /* loaded from: classes6.dex */
    public class OooO00o implements z70 {
        @Override // com.google.android.exoplayer2.util.z70
        public boolean OooO00o(int i, List<q70> list) {
            return true;
        }

        @Override // com.google.android.exoplayer2.util.z70
        public boolean OooO0O0(int i, List<q70> list, boolean z) {
            return true;
        }

        @Override // com.google.android.exoplayer2.util.z70
        public void OooO0OO(int i, p70 p70Var) {
        }

        @Override // com.google.android.exoplayer2.util.z70
        public boolean OooO0Oo(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException {
            bufferedSource.skip(i2);
            return true;
        }
    }

    boolean OooO00o(int i, List<q70> list);

    boolean OooO0O0(int i, List<q70> list, boolean z);

    void OooO0OO(int i, p70 p70Var);

    boolean OooO0Oo(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException;
}
