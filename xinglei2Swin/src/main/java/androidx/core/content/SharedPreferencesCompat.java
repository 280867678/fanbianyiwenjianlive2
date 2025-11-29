package androidx.core.content;

import android.content.SharedPreferences.Editor;
import androidx.annotation.NonNull;

@Deprecated
public final class SharedPreferencesCompat {

    @Deprecated
    public static final class EditorCompat {
        private static EditorCompat sInstance;
        private final Helper mHelper = new Helper();

        private static class Helper {
            Helper() {
            }

            public void apply(@androidx.annotation.NonNull android.content.SharedPreferences.Editor r1) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r0 = this;
                r1.apply();	 Catch:{ AbstractMethodError -> 0x0004 }
                goto L_0x0007;
            L_0x0004:
                r1.commit();
            L_0x0007:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.SharedPreferencesCompat.EditorCompat.Helper.apply(android.content.SharedPreferences$Editor):void");
            }
        }

        private EditorCompat() {
        }

        @Deprecated
        public static EditorCompat getInstance() {
            if (sInstance == null) {
                sInstance = new EditorCompat();
            }
            return sInstance;
        }

        @Deprecated
        public void apply(@NonNull Editor editor) {
            this.mHelper.apply(editor);
        }
    }

    private SharedPreferencesCompat() {
    }
}
