package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.w90;
import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes6.dex */
public abstract class z90 extends Enum<z90> {
    public static final /* synthetic */ z90[] o0OOO0o;
    public static final z90 oo000o;
    public static final z90 OooO0Oo = new OooOo00("Data", 0);
    public static final z90 OooO0o0 = new z90("CharacterReferenceInData", 1) { // from class: com.google.android.exoplayer2.util.z90.o0ooOOo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOOO(y90Var, z90.OooO0Oo);
        }
    };
    public static final z90 OooO0o = new z90("Rcdata", 2) { // from class: com.google.android.exoplayer2.util.z90.o00000O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooOOo02 = o90Var.OooOOo0();
            if (OooOOo02 == 0) {
                y90Var.OooOOo(this);
                o90Var.OooO00o();
                y90Var.OooO((char) 65533);
            } else if (OooOOo02 == '&') {
                y90Var.OooO00o(z90.OooO0oO);
            } else if (OooOOo02 == '<') {
                y90Var.OooO00o(z90.OooOOO);
            } else if (OooOOo02 != 65535) {
                y90Var.OooOO0(o90Var.OooOOO0(WebvttCueParser.CHAR_AMPERSAND, WebvttCueParser.CHAR_LESS_THAN, 0));
            } else {
                y90Var.OooOO0O(new w90.OooO());
            }
        }
    };
    public static final z90 OooO0oO = new z90("CharacterReferenceInRcdata", 3) { // from class: com.google.android.exoplayer2.util.z90.o000
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOOO(y90Var, z90.OooO0o);
        }
    };
    public static final z90 OooO0oo = new z90("Rawtext", 4) { // from class: com.google.android.exoplayer2.util.z90.o000OO00
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOOo(y90Var, o90Var, this, z90.OooOOo0);
        }
    };
    public static final z90 OooO = new z90("ScriptData", 5) { // from class: com.google.android.exoplayer2.util.z90.o00O00O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOOo(y90Var, o90Var, this, z90.OooOo00);
        }
    };
    public static final z90 OooOO0 = new z90("PLAINTEXT", 6) { // from class: com.google.android.exoplayer2.util.z90.oOO00O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooOOo02 = o90Var.OooOOo0();
            if (OooOOo02 == 0) {
                y90Var.OooOOo(this);
                o90Var.OooO00o();
                y90Var.OooO((char) 65533);
            } else if (OooOOo02 != 65535) {
                y90Var.OooOO0(o90Var.OooOO0O((char) 0));
            } else {
                y90Var.OooOO0O(new w90.OooO());
            }
        }
    };
    public static final z90 OooOO0O = new z90("TagOpen", 7) { // from class: com.google.android.exoplayer2.util.z90.o00O00OO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooOOo02 = o90Var.OooOOo0();
            if (OooOOo02 == '!') {
                y90Var.OooO00o(z90.OoooOO0);
            } else if (OooOOo02 == '/') {
                y90Var.OooO00o(z90.OooOO0o);
            } else if (OooOOo02 == '?') {
                y90Var.OooO00o(z90.OoooO);
            } else if (o90Var.OooOoo0()) {
                y90Var.OooO0oO(true);
                y90Var.OooOo0(z90.OooOOO0);
            } else {
                y90Var.OooOOo(this);
                y90Var.OooO(WebvttCueParser.CHAR_LESS_THAN);
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OooOO0o = new z90("EndTagOpen", 8) { // from class: com.google.android.exoplayer2.util.z90.o00O00o0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOOo()) {
                y90Var.OooOOOo(this);
                y90Var.OooOO0("</");
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (o90Var.OooOoo0()) {
                y90Var.OooO0oO(false);
                y90Var.OooOo0(z90.OooOOO0);
            } else if (o90Var.OooOo0O(WebvttCueParser.CHAR_GREATER_THAN)) {
                y90Var.OooOOo(this);
                y90Var.OooO00o(z90.OooO0Oo);
            } else {
                y90Var.OooOOo(this);
                y90Var.OooO00o(z90.OoooO);
            }
        }
    };
    public static final z90 OooOOO0 = new z90("TagName", 9) { // from class: com.google.android.exoplayer2.util.z90.OooO00o
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            y90Var.OooO.OooOo0(o90Var.OooOO0());
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 != 0) {
                if (OooO0Oo2 != ' ') {
                    if (OooO0Oo2 == '/') {
                        y90Var.OooOo0(z90.OoooO0O);
                        return;
                    } else if (OooO0Oo2 == '>') {
                        y90Var.OooOOOO();
                        y90Var.OooOo0(z90.OooO0Oo);
                        return;
                    } else if (OooO0Oo2 == 65535) {
                        y90Var.OooOOOo(this);
                        y90Var.OooOo0(z90.OooO0Oo);
                        return;
                    } else if (!(OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r')) {
                        return;
                    }
                }
                y90Var.OooOo0(z90.Oooo0OO);
                return;
            }
            y90Var.OooO.OooOo0(z90.o0ooOoO);
        }
    };
    public static final z90 OooOOO = new z90("RcdataLessthanSign", 10) { // from class: com.google.android.exoplayer2.util.z90.OooO0O0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOo0O(WebvttCueParser.CHAR_SLASH)) {
                y90Var.OooO0oo();
                y90Var.OooO00o(z90.OooOOOO);
                return;
            }
            if (o90Var.OooOoo0() && y90Var.OooO0O0() != null) {
                if (!o90Var.OooOOOo("</" + y90Var.OooO0O0())) {
                    w90.OooOOO0 OooO0oO2 = y90Var.OooO0oO(false);
                    OooO0oO2.OooOoOO(y90Var.OooO0O0());
                    y90Var.OooO = OooO0oO2;
                    y90Var.OooOOOO();
                    o90Var.Oooo00o();
                    y90Var.OooOo0(z90.OooO0Oo);
                    return;
                }
            }
            y90Var.OooOO0("<");
            y90Var.OooOo0(z90.OooO0o);
        }
    };
    public static final z90 OooOOOO = new z90("RCDATAEndTagOpen", 11) { // from class: com.google.android.exoplayer2.util.z90.OooO0OO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOoo0()) {
                y90Var.OooO0oO(false);
                y90Var.OooO.OooOo00(o90Var.OooOOo0());
                y90Var.OooO0oo.append(o90Var.OooOOo0());
                y90Var.OooO00o(z90.OooOOOo);
                return;
            }
            y90Var.OooOO0("</");
            y90Var.OooOo0(z90.OooO0o);
        }
    };
    public static final z90 OooOOOo = new z90("RCDATAEndTagName", 12) { // from class: com.google.android.exoplayer2.util.z90.OooO0o
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOoo0()) {
                String OooO0oo2 = o90Var.OooO0oo();
                y90Var.OooO.OooOo0(OooO0oo2);
                y90Var.OooO0oo.append(OooO0oo2);
                return;
            }
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r' || OooO0Oo2 == ' ') {
                if (y90Var.OooOOoo()) {
                    y90Var.OooOo0(z90.Oooo0OO);
                } else {
                    OooOOo(y90Var, o90Var);
                }
            } else if (OooO0Oo2 != '/') {
                if (OooO0Oo2 != '>') {
                    OooOOo(y90Var, o90Var);
                } else if (y90Var.OooOOoo()) {
                    y90Var.OooOOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                } else {
                    OooOOo(y90Var, o90Var);
                }
            } else if (y90Var.OooOOoo()) {
                y90Var.OooOo0(z90.OoooO0O);
            } else {
                OooOOo(y90Var, o90Var);
            }
        }

        public final void OooOOo(y90 y90Var, o90 o90Var) {
            y90Var.OooOO0("</" + y90Var.OooO0oo.toString());
            o90Var.Oooo00o();
            y90Var.OooOo0(z90.OooO0o);
        }
    };
    public static final z90 OooOOo0 = new z90("RawtextLessthanSign", 13) { // from class: com.google.android.exoplayer2.util.z90.OooO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOo0O(WebvttCueParser.CHAR_SLASH)) {
                y90Var.OooO0oo();
                y90Var.OooO00o(z90.OooOOo);
                return;
            }
            y90Var.OooO(WebvttCueParser.CHAR_LESS_THAN);
            y90Var.OooOo0(z90.OooO0oo);
        }
    };
    public static final z90 OooOOo = new z90("RawtextEndTagOpen", 14) { // from class: com.google.android.exoplayer2.util.z90.OooOO0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOo0(y90Var, o90Var, z90.OooOOoo, z90.OooO0oo);
        }
    };
    public static final z90 OooOOoo = new z90("RawtextEndTagName", 15) { // from class: com.google.android.exoplayer2.util.z90.OooOO0O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOO0(y90Var, o90Var, z90.OooO0oo);
        }
    };
    public static final z90 OooOo00 = new z90("ScriptDataLessthanSign", 16) { // from class: com.google.android.exoplayer2.util.z90.OooOOO0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '!') {
                y90Var.OooOO0("<!");
                y90Var.OooOo0(z90.OooOo0o);
            } else if (OooO0Oo2 != '/') {
                y90Var.OooOO0("<");
                o90Var.Oooo00o();
                y90Var.OooOo0(z90.OooO);
            } else {
                y90Var.OooO0oo();
                y90Var.OooOo0(z90.OooOo0);
            }
        }
    };
    public static final z90 OooOo0 = new z90("ScriptDataEndTagOpen", 17) { // from class: com.google.android.exoplayer2.util.z90.OooOOO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOo0(y90Var, o90Var, z90.OooOo0O, z90.OooO);
        }
    };
    public static final z90 OooOo0O = new z90("ScriptDataEndTagName", 18) { // from class: com.google.android.exoplayer2.util.z90.OooOOOO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOO0(y90Var, o90Var, z90.OooO);
        }
    };
    public static final z90 OooOo0o = new z90("ScriptDataEscapeStart", 19) { // from class: com.google.android.exoplayer2.util.z90.OooOo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOo0O('-')) {
                y90Var.OooO('-');
                y90Var.OooO00o(z90.OooOo);
                return;
            }
            y90Var.OooOo0(z90.OooO);
        }
    };
    public static final z90 OooOo = new z90("ScriptDataEscapeStartDash", 20) { // from class: com.google.android.exoplayer2.util.z90.Oooo000
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOo0O('-')) {
                y90Var.OooO('-');
                y90Var.OooO00o(z90.OooOoOO);
                return;
            }
            y90Var.OooOo0(z90.OooO);
        }
    };
    public static final z90 OooOoO0 = new z90("ScriptDataEscaped", 21) { // from class: com.google.android.exoplayer2.util.z90.Oooo0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOOo()) {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
                return;
            }
            char OooOOo02 = o90Var.OooOOo0();
            if (OooOOo02 == 0) {
                y90Var.OooOOo(this);
                o90Var.OooO00o();
                y90Var.OooO((char) 65533);
            } else if (OooOOo02 == '-') {
                y90Var.OooO('-');
                y90Var.OooO00o(z90.OooOoO);
            } else if (OooOOo02 != '<') {
                y90Var.OooOO0(o90Var.OooOOO0('-', WebvttCueParser.CHAR_LESS_THAN, 0));
            } else {
                y90Var.OooO00o(z90.OooOoo0);
            }
        }
    };
    public static final z90 OooOoO = new z90("ScriptDataEscapedDash", 22) { // from class: com.google.android.exoplayer2.util.z90.o000oOoO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOOo()) {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
                return;
            }
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO((char) 65533);
                y90Var.OooOo0(z90.OooOoO0);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.OooOoOO);
            } else if (OooO0Oo2 != '<') {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.OooOoO0);
            } else {
                y90Var.OooOo0(z90.OooOoo0);
            }
        }
    };
    public static final z90 OooOoOO = new z90("ScriptDataEscapedDashDash", 23) { // from class: com.google.android.exoplayer2.util.z90.o0OoOo0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOOo()) {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
                return;
            }
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO((char) 65533);
                y90Var.OooOo0(z90.OooOoO0);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooO(OooO0Oo2);
            } else if (OooO0Oo2 == '<') {
                y90Var.OooOo0(z90.OooOoo0);
            } else if (OooO0Oo2 != '>') {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.OooOoO0);
            } else {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.OooO);
            }
        }
    };
    public static final z90 OooOoo0 = new z90("ScriptDataEscapedLessthanSign", 24) { // from class: com.google.android.exoplayer2.util.z90.o00O0O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOoo0()) {
                y90Var.OooO0oo();
                y90Var.OooO0oo.append(o90Var.OooOOo0());
                y90Var.OooOO0("<" + o90Var.OooOOo0());
                y90Var.OooO00o(z90.OooOooo);
            } else if (o90Var.OooOo0O(WebvttCueParser.CHAR_SLASH)) {
                y90Var.OooO0oo();
                y90Var.OooO00o(z90.OooOoo);
            } else {
                y90Var.OooO(WebvttCueParser.CHAR_LESS_THAN);
                y90Var.OooOo0(z90.OooOoO0);
            }
        }
    };
    public static final z90 OooOoo = new z90("ScriptDataEscapedEndTagOpen", 25) { // from class: com.google.android.exoplayer2.util.z90.o00Oo0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOoo0()) {
                y90Var.OooO0oO(false);
                y90Var.OooO.OooOo00(o90Var.OooOOo0());
                y90Var.OooO0oo.append(o90Var.OooOOo0());
                y90Var.OooO00o(z90.OooOooO);
                return;
            }
            y90Var.OooOO0("</");
            y90Var.OooOo0(z90.OooOoO0);
        }
    };
    public static final z90 OooOooO = new z90("ScriptDataEscapedEndTagName", 26) { // from class: com.google.android.exoplayer2.util.z90.o00Ooo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOOO0(y90Var, o90Var, z90.OooOoO0);
        }
    };
    public static final z90 OooOooo = new z90("ScriptDataDoubleEscapeStart", 27) { // from class: com.google.android.exoplayer2.util.z90.oo000o
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOO0o(y90Var, o90Var, z90.Oooo000, z90.OooOoO0);
        }
    };
    public static final z90 Oooo000 = new z90("ScriptDataDoubleEscaped", 28) { // from class: com.google.android.exoplayer2.util.z90.o00oO0o
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooOOo02 = o90Var.OooOOo0();
            if (OooOOo02 == 0) {
                y90Var.OooOOo(this);
                o90Var.OooO00o();
                y90Var.OooO((char) 65533);
            } else if (OooOOo02 == '-') {
                y90Var.OooO(OooOOo02);
                y90Var.OooO00o(z90.Oooo00O);
            } else if (OooOOo02 == '<') {
                y90Var.OooO(OooOOo02);
                y90Var.OooO00o(z90.Oooo0);
            } else if (OooOOo02 != 65535) {
                y90Var.OooOO0(o90Var.OooOOO0('-', WebvttCueParser.CHAR_LESS_THAN, 0));
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 Oooo00O = new z90("ScriptDataDoubleEscapedDash", 29) { // from class: com.google.android.exoplayer2.util.z90.o0OOO0o
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO((char) 65533);
                y90Var.OooOo0(z90.Oooo000);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.Oooo00o);
            } else if (OooO0Oo2 == '<') {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.Oooo0);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.Oooo000);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 Oooo00o = new z90("ScriptDataDoubleEscapedDashDash", 30) { // from class: com.google.android.exoplayer2.util.z90.o0Oo0oo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO((char) 65533);
                y90Var.OooOo0(z90.Oooo000);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooO(OooO0Oo2);
            } else if (OooO0Oo2 == '<') {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.Oooo0);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.OooO);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooO(OooO0Oo2);
                y90Var.OooOo0(z90.Oooo000);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 Oooo0 = new z90("ScriptDataDoubleEscapedLessthanSign", 31) { // from class: com.google.android.exoplayer2.util.z90.o0OO00O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOo0O(WebvttCueParser.CHAR_SLASH)) {
                y90Var.OooO(WebvttCueParser.CHAR_SLASH);
                y90Var.OooO0oo();
                y90Var.OooO00o(z90.Oooo0O0);
                return;
            }
            y90Var.OooOo0(z90.Oooo000);
        }
    };
    public static final z90 Oooo0O0 = new z90("ScriptDataDoubleEscapeEnd", 32) { // from class: com.google.android.exoplayer2.util.z90.oo0o0Oo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            z90.OooOO0o(y90Var, o90Var, z90.OooOoO0, z90.Oooo000);
        }
    };
    public static final z90 Oooo0OO = new z90("BeforeAttributeName", 33) { // from class: com.google.android.exoplayer2.util.z90.o0O0O00
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO.OooOoo0();
                o90Var.Oooo00o();
                y90Var.OooOo0(z90.Oooo0o0);
            } else if (OooO0Oo2 != ' ') {
                if (!(OooO0Oo2 == '\"' || OooO0Oo2 == '\'')) {
                    if (OooO0Oo2 == '/') {
                        y90Var.OooOo0(z90.OoooO0O);
                        return;
                    } else if (OooO0Oo2 == 65535) {
                        y90Var.OooOOOo(this);
                        y90Var.OooOo0(z90.OooO0Oo);
                        return;
                    } else if (OooO0Oo2 != '\t' && OooO0Oo2 != '\n' && OooO0Oo2 != '\f' && OooO0Oo2 != '\r') {
                        switch (OooO0Oo2) {
                            case '<':
                            case '=':
                                break;
                            case '>':
                                y90Var.OooOOOO();
                                y90Var.OooOo0(z90.OooO0Oo);
                                return;
                            default:
                                y90Var.OooO.OooOoo0();
                                o90Var.Oooo00o();
                                y90Var.OooOo0(z90.Oooo0o0);
                                return;
                        }
                    } else {
                        return;
                    }
                }
                y90Var.OooOOo(this);
                y90Var.OooO.OooOoo0();
                y90Var.OooO.OooOOOO(OooO0Oo2);
                y90Var.OooOo0(z90.Oooo0o0);
            }
        }
    };
    public static final z90 Oooo0o0 = new z90("AttributeName", 34) { // from class: com.google.android.exoplayer2.util.z90.o000OOo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            y90Var.OooO.OooOOOo(o90Var.OooOOO(z90.o0ooOO0));
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 != 0) {
                if (OooO0Oo2 != ' ') {
                    if (!(OooO0Oo2 == '\"' || OooO0Oo2 == '\'')) {
                        if (OooO0Oo2 == '/') {
                            y90Var.OooOo0(z90.OoooO0O);
                            return;
                        } else if (OooO0Oo2 == 65535) {
                            y90Var.OooOOOo(this);
                            y90Var.OooOo0(z90.OooO0Oo);
                            return;
                        } else if (!(OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r')) {
                            switch (OooO0Oo2) {
                                case '<':
                                    break;
                                case '=':
                                    y90Var.OooOo0(z90.Oooo0oO);
                                    return;
                                case '>':
                                    y90Var.OooOOOO();
                                    y90Var.OooOo0(z90.OooO0Oo);
                                    return;
                                default:
                                    return;
                            }
                        }
                    }
                    y90Var.OooOOo(this);
                    y90Var.OooO.OooOOOO(OooO0Oo2);
                    return;
                }
                y90Var.OooOo0(z90.Oooo0o);
                return;
            }
            y90Var.OooOOo(this);
            y90Var.OooO.OooOOOO((char) 65533);
        }
    };
    public static final z90 Oooo0o = new z90("AfterAttributeName", 35) { // from class: com.google.android.exoplayer2.util.z90.o000000
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO.OooOOOO((char) 65533);
                y90Var.OooOo0(z90.Oooo0o0);
            } else if (OooO0Oo2 != ' ') {
                if (!(OooO0Oo2 == '\"' || OooO0Oo2 == '\'')) {
                    if (OooO0Oo2 == '/') {
                        y90Var.OooOo0(z90.OoooO0O);
                        return;
                    } else if (OooO0Oo2 == 65535) {
                        y90Var.OooOOOo(this);
                        y90Var.OooOo0(z90.OooO0Oo);
                        return;
                    } else if (OooO0Oo2 != '\t' && OooO0Oo2 != '\n' && OooO0Oo2 != '\f' && OooO0Oo2 != '\r') {
                        switch (OooO0Oo2) {
                            case '<':
                                break;
                            case '=':
                                y90Var.OooOo0(z90.Oooo0oO);
                                return;
                            case '>':
                                y90Var.OooOOOO();
                                y90Var.OooOo0(z90.OooO0Oo);
                                return;
                            default:
                                y90Var.OooO.OooOoo0();
                                o90Var.Oooo00o();
                                y90Var.OooOo0(z90.Oooo0o0);
                                return;
                        }
                    } else {
                        return;
                    }
                }
                y90Var.OooOOo(this);
                y90Var.OooO.OooOoo0();
                y90Var.OooO.OooOOOO(OooO0Oo2);
                y90Var.OooOo0(z90.Oooo0o0);
            }
        }
    };
    public static final z90 Oooo0oO = new z90("BeforeAttributeValue", 36) { // from class: com.google.android.exoplayer2.util.z90.o000000O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO.OooOOo0((char) 65533);
                y90Var.OooOo0(z90.OoooO00);
            } else if (OooO0Oo2 == ' ') {
            } else {
                if (OooO0Oo2 != '\"') {
                    if (OooO0Oo2 != '`') {
                        if (OooO0Oo2 == 65535) {
                            y90Var.OooOOOo(this);
                            y90Var.OooOOOO();
                            y90Var.OooOo0(z90.OooO0Oo);
                            return;
                        } else if (OooO0Oo2 != '\t' && OooO0Oo2 != '\n' && OooO0Oo2 != '\f' && OooO0Oo2 != '\r') {
                            if (OooO0Oo2 == '&') {
                                o90Var.Oooo00o();
                                y90Var.OooOo0(z90.OoooO00);
                                return;
                            } else if (OooO0Oo2 != '\'') {
                                switch (OooO0Oo2) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        y90Var.OooOOo(this);
                                        y90Var.OooOOOO();
                                        y90Var.OooOo0(z90.OooO0Oo);
                                        return;
                                    default:
                                        o90Var.Oooo00o();
                                        y90Var.OooOo0(z90.OoooO00);
                                        return;
                                }
                            } else {
                                y90Var.OooOo0(z90.Oooo);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    y90Var.OooOOo(this);
                    y90Var.OooO.OooOOo0(OooO0Oo2);
                    y90Var.OooOo0(z90.OoooO00);
                    return;
                }
                y90Var.OooOo0(z90.Oooo0oo);
            }
        }
    };
    public static final z90 Oooo0oo = new z90("AttributeValue_doubleQuoted", 37) { // from class: com.google.android.exoplayer2.util.z90.o00000
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            String OooOOO02 = o90Var.OooOOO0(z90.o00oO0O);
            if (OooOOO02.length() > 0) {
                y90Var.OooO.OooOOo(OooOOO02);
            } else {
                y90Var.OooO.OooOooo();
            }
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO.OooOOo0((char) 65533);
            } else if (OooO0Oo2 == '\"') {
                y90Var.OooOo0(z90.OoooO0);
            } else if (OooO0Oo2 == '&') {
                int[] OooO0Oo3 = y90Var.OooO0Oo('\"', true);
                if (OooO0Oo3 != null) {
                    y90Var.OooO.OooOOoo(OooO0Oo3);
                } else {
                    y90Var.OooO.OooOOo0(WebvttCueParser.CHAR_AMPERSAND);
                }
            } else if (OooO0Oo2 == 65535) {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 Oooo = new z90("AttributeValue_singleQuoted", 38) { // from class: com.google.android.exoplayer2.util.z90.o00000O0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            String OooOOO02 = o90Var.OooOOO0(z90.o00oO0o);
            if (OooOOO02.length() > 0) {
                y90Var.OooO.OooOOo(OooOOO02);
            } else {
                y90Var.OooO.OooOooo();
            }
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO.OooOOo0((char) 65533);
            } else if (OooO0Oo2 == 65535) {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 == '&') {
                int[] OooO0Oo3 = y90Var.OooO0Oo('\'', true);
                if (OooO0Oo3 != null) {
                    y90Var.OooO.OooOOoo(OooO0Oo3);
                } else {
                    y90Var.OooO.OooOOo0(WebvttCueParser.CHAR_AMPERSAND);
                }
            } else if (OooO0Oo2 == '\'') {
                y90Var.OooOo0(z90.OoooO0);
            }
        }
    };
    public static final z90 OoooO00 = new z90("AttributeValue_unquoted", 39) { // from class: com.google.android.exoplayer2.util.z90.o00000OO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            String OooOOO2 = o90Var.OooOOO(z90.o0ooOOo);
            if (OooOOO2.length() > 0) {
                y90Var.OooO.OooOOo(OooOOO2);
            }
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 != 0) {
                if (OooO0Oo2 != ' ') {
                    if (!(OooO0Oo2 == '\"' || OooO0Oo2 == '`')) {
                        if (OooO0Oo2 == 65535) {
                            y90Var.OooOOOo(this);
                            y90Var.OooOo0(z90.OooO0Oo);
                            return;
                        } else if (!(OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r')) {
                            if (OooO0Oo2 == '&') {
                                int[] OooO0Oo3 = y90Var.OooO0Oo(Character.valueOf(WebvttCueParser.CHAR_GREATER_THAN), true);
                                if (OooO0Oo3 != null) {
                                    y90Var.OooO.OooOOoo(OooO0Oo3);
                                    return;
                                } else {
                                    y90Var.OooO.OooOOo0(WebvttCueParser.CHAR_AMPERSAND);
                                    return;
                                }
                            } else if (OooO0Oo2 != '\'') {
                                switch (OooO0Oo2) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        y90Var.OooOOOO();
                                        y90Var.OooOo0(z90.OooO0Oo);
                                        return;
                                    default:
                                        return;
                                }
                            }
                        }
                    }
                    y90Var.OooOOo(this);
                    y90Var.OooO.OooOOo0(OooO0Oo2);
                    return;
                }
                y90Var.OooOo0(z90.Oooo0OO);
                return;
            }
            y90Var.OooOOo(this);
            y90Var.OooO.OooOOo0((char) 65533);
        }
    };
    public static final z90 OoooO0 = new z90("AfterAttributeValue_quoted", 40) { // from class: com.google.android.exoplayer2.util.z90.o0000Ooo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r' || OooO0Oo2 == ' ') {
                y90Var.OooOo0(z90.Oooo0OO);
            } else if (OooO0Oo2 == '/') {
                y90Var.OooOo0(z90.OoooO0O);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOo(this);
                o90Var.Oooo00o();
                y90Var.OooOo0(z90.Oooo0OO);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OoooO0O = new z90("SelfClosingStartTag", 41) { // from class: com.google.android.exoplayer2.util.z90.o0000
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '>') {
                y90Var.OooO.OooO = true;
                y90Var.OooOOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOo(this);
                o90Var.Oooo00o();
                y90Var.OooOo0(z90.Oooo0OO);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OoooO = new z90("BogusComment", 42) { // from class: com.google.android.exoplayer2.util.z90.o0000O00
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            o90Var.Oooo00o();
            w90.OooO0OO oooO0OO = new w90.OooO0OO();
            oooO0OO.OooO0O0.append(o90Var.OooOO0O(WebvttCueParser.CHAR_GREATER_THAN));
            y90Var.OooOO0O(oooO0OO);
            y90Var.OooO00o(z90.OooO0Oo);
        }
    };
    public static final z90 OoooOO0 = new z90("MarkupDeclarationOpen", 43) { // from class: com.google.android.exoplayer2.util.z90.o0000oo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOo00("--")) {
                y90Var.OooO0o0();
                y90Var.OooOo0(z90.o000oOoO);
            } else if (o90Var.OooOo0("DOCTYPE")) {
                y90Var.OooOo0(z90.Ooooo00);
            } else if (o90Var.OooOo00("[CDATA[")) {
                y90Var.OooOo0(z90.oo000o);
            } else {
                y90Var.OooOOo(this);
                y90Var.OooO00o(z90.OoooO);
            }
        }
    };
    public static final z90 o000oOoO = new z90("CommentStart", 44) { // from class: com.google.android.exoplayer2.util.z90.o0000O0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooOOO.OooO0O0.append((char) 65533);
                y90Var.OooOo0(z90.OoooOOo);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooOo0(z90.OoooOOO);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOo(this);
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOO.OooO0O0.append(OooO0Oo2);
                y90Var.OooOo0(z90.OoooOOo);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OoooOOO = new z90("CommentStartDash", 45) { // from class: com.google.android.exoplayer2.util.z90.o0000O0O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooOOO.OooO0O0.append((char) 65533);
                y90Var.OooOo0(z90.OoooOOo);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooOo0(z90.OoooOOO);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOo(this);
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOO.OooO0O0.append(OooO0Oo2);
                y90Var.OooOo0(z90.OoooOOo);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OoooOOo = new z90("Comment", 46) { // from class: com.google.android.exoplayer2.util.z90.o000OO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooOOo02 = o90Var.OooOOo0();
            if (OooOOo02 == 0) {
                y90Var.OooOOo(this);
                o90Var.OooO00o();
                y90Var.OooOOO.OooO0O0.append((char) 65533);
            } else if (OooOOo02 == '-') {
                y90Var.OooO00o(z90.OoooOo0);
            } else if (OooOOo02 != 65535) {
                y90Var.OooOOO.OooO0O0.append(o90Var.OooOOO0('-', 0));
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OoooOo0 = new z90("CommentEndDash", 47) { // from class: com.google.android.exoplayer2.util.z90.o0000O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                StringBuilder sb = y90Var.OooOOO.OooO0O0;
                sb.append('-');
                sb.append((char) 65533);
                y90Var.OooOo0(z90.OoooOOo);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooOo0(z90.OoooOoO);
            } else if (OooO0Oo2 != 65535) {
                StringBuilder sb2 = y90Var.OooOOO.OooO0O0;
                sb2.append('-');
                sb2.append(OooO0Oo2);
                y90Var.OooOo0(z90.OoooOOo);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OoooOoO = new z90("CommentEnd", 48) { // from class: com.google.android.exoplayer2.util.z90.o0000OO0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                StringBuilder sb = y90Var.OooOOO.OooO0O0;
                sb.append("--");
                sb.append((char) 65533);
                y90Var.OooOo0(z90.OoooOOo);
            } else if (OooO0Oo2 == '!') {
                y90Var.OooOOo(this);
                y90Var.OooOo0(z90.OoooOoo);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooOOo(this);
                y90Var.OooOOO.OooO0O0.append('-');
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOo(this);
                StringBuilder sb2 = y90Var.OooOOO.OooO0O0;
                sb2.append("--");
                sb2.append(OooO0Oo2);
                y90Var.OooOo0(z90.OoooOOo);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OoooOoo = new z90("CommentEndBang", 49) { // from class: com.google.android.exoplayer2.util.z90.o000O000
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                StringBuilder sb = y90Var.OooOOO.OooO0O0;
                sb.append("--!");
                sb.append((char) 65533);
                y90Var.OooOo0(z90.OoooOOo);
            } else if (OooO0Oo2 == '-') {
                y90Var.OooOOO.OooO0O0.append("--!");
                y90Var.OooOo0(z90.OoooOo0);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                StringBuilder sb2 = y90Var.OooOOO.OooO0O0;
                sb2.append("--!");
                sb2.append(OooO0Oo2);
                y90Var.OooOo0(z90.OoooOOo);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 Ooooo00 = new z90("Doctype", 50) { // from class: com.google.android.exoplayer2.util.z90.o000O0o
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r' || OooO0Oo2 == ' ') {
                y90Var.OooOo0(z90.Ooooo0o);
                return;
            }
            if (OooO0Oo2 != '>') {
                if (OooO0Oo2 != 65535) {
                    y90Var.OooOOo(this);
                    y90Var.OooOo0(z90.Ooooo0o);
                    return;
                }
                y90Var.OooOOOo(this);
            }
            y90Var.OooOOo(this);
            y90Var.OooO0o();
            y90Var.OooOOO0.OooO0o = true;
            y90Var.OooOOO();
            y90Var.OooOo0(z90.OooO0Oo);
        }
    };
    public static final z90 Ooooo0o = new z90("BeforeDoctypeName", 51) { // from class: com.google.android.exoplayer2.util.z90.o000Oo0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOoo0()) {
                y90Var.OooO0o();
                y90Var.OooOo0(z90.OooooO0);
                return;
            }
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO0o();
                y90Var.OooOOO0.OooO0O0.append((char) 65533);
                y90Var.OooOo0(z90.OooooO0);
            } else if (OooO0Oo2 == ' ') {
            } else {
                if (OooO0Oo2 == 65535) {
                    y90Var.OooOOOo(this);
                    y90Var.OooO0o();
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                } else if (OooO0Oo2 != '\t' && OooO0Oo2 != '\n' && OooO0Oo2 != '\f' && OooO0Oo2 != '\r') {
                    y90Var.OooO0o();
                    y90Var.OooOOO0.OooO0O0.append(OooO0Oo2);
                    y90Var.OooOo0(z90.OooooO0);
                }
            }
        }
    };
    public static final z90 OooooO0 = new z90("DoctypeName", 52) { // from class: com.google.android.exoplayer2.util.z90.o000O00
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOoo0()) {
                y90Var.OooOOO0.OooO0O0.append(o90Var.OooO0oo());
                return;
            }
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 != 0) {
                if (OooO0Oo2 != ' ') {
                    if (OooO0Oo2 == '>') {
                        y90Var.OooOOO();
                        y90Var.OooOo0(z90.OooO0Oo);
                        return;
                    } else if (OooO0Oo2 == 65535) {
                        y90Var.OooOOOo(this);
                        y90Var.OooOOO0.OooO0o = true;
                        y90Var.OooOOO();
                        y90Var.OooOo0(z90.OooO0Oo);
                        return;
                    } else if (!(OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r')) {
                        y90Var.OooOOO0.OooO0O0.append(OooO0Oo2);
                        return;
                    }
                }
                y90Var.OooOo0(z90.OooooOO);
                return;
            }
            y90Var.OooOOo(this);
            y90Var.OooOOO0.OooO0O0.append((char) 65533);
        }
    };
    public static final z90 OooooOO = new z90("AfterDoctypeName", 53) { // from class: com.google.android.exoplayer2.util.z90.o000O00O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            if (o90Var.OooOOo()) {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (o90Var.OooOo('\t', '\n', '\r', '\f', WebvttCueParser.CHAR_SPACE)) {
                o90Var.OooO00o();
            } else if (o90Var.OooOo0O(WebvttCueParser.CHAR_GREATER_THAN)) {
                y90Var.OooOOO();
                y90Var.OooO00o(z90.OooO0Oo);
            } else if (o90Var.OooOo0("PUBLIC")) {
                y90Var.OooOOO0.OooO0OO = "PUBLIC";
                y90Var.OooOo0(z90.OooooOo);
            } else if (o90Var.OooOo0("SYSTEM")) {
                y90Var.OooOOO0.OooO0OO = "SYSTEM";
                y90Var.OooOo0(z90.ooOO);
            } else {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooO00o(z90.o00ooo);
            }
        }
    };
    public static final z90 OooooOo = new z90("AfterDoctypePublicKeyword", 54) { // from class: com.google.android.exoplayer2.util.z90.o000O0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r' || OooO0Oo2 == ' ') {
                y90Var.OooOo0(z90.Oooooo0);
            } else if (OooO0Oo2 == '\"') {
                y90Var.OooOOo(this);
                y90Var.OooOo0(z90.Oooooo);
            } else if (OooO0Oo2 == '\'') {
                y90Var.OooOOo(this);
                y90Var.OooOo0(z90.OoooooO);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOo0(z90.o00ooo);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 Oooooo0 = new z90("BeforeDoctypePublicIdentifier", 55) { // from class: com.google.android.exoplayer2.util.z90.o000O0Oo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 != '\t' && OooO0Oo2 != '\n' && OooO0Oo2 != '\f' && OooO0Oo2 != '\r' && OooO0Oo2 != ' ') {
                if (OooO0Oo2 == '\"') {
                    y90Var.OooOo0(z90.Oooooo);
                } else if (OooO0Oo2 == '\'') {
                    y90Var.OooOo0(z90.OoooooO);
                } else if (OooO0Oo2 == '>') {
                    y90Var.OooOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                } else if (OooO0Oo2 != 65535) {
                    y90Var.OooOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOo0(z90.o00ooo);
                } else {
                    y90Var.OooOOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                }
            }
        }
    };
    public static final z90 Oooooo = new z90("DoctypePublicIdentifier_doubleQuoted", 56) { // from class: com.google.android.exoplayer2.util.z90.o000OO0O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0Oo.append((char) 65533);
            } else if (OooO0Oo2 == '\"') {
                y90Var.OooOo0(z90.Ooooooo);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOO0.OooO0Oo.append(OooO0Oo2);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 OoooooO = new z90("DoctypePublicIdentifier_singleQuoted", 57) { // from class: com.google.android.exoplayer2.util.z90.o000O0O0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0Oo.append((char) 65533);
            } else if (OooO0Oo2 == '\'') {
                y90Var.OooOo0(z90.Ooooooo);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOO0.OooO0Oo.append(OooO0Oo2);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 Ooooooo = new z90("AfterDoctypePublicIdentifier", 58) { // from class: com.google.android.exoplayer2.util.z90.o000O
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r' || OooO0Oo2 == ' ') {
                y90Var.OooOo0(z90.o0OoOo0);
            } else if (OooO0Oo2 == '\"') {
                y90Var.OooOOo(this);
                y90Var.OooOo0(z90.o00Oo0);
            } else if (OooO0Oo2 == '\'') {
                y90Var.OooOOo(this);
                y90Var.OooOo0(z90.o00Ooo);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOo0(z90.o00ooo);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 o0OoOo0 = new z90("BetweenDoctypePublicAndSystemIdentifiers", 59) { // from class: com.google.android.exoplayer2.util.z90.o000OOo0
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 != '\t' && OooO0Oo2 != '\n' && OooO0Oo2 != '\f' && OooO0Oo2 != '\r' && OooO0Oo2 != ' ') {
                if (OooO0Oo2 == '\"') {
                    y90Var.OooOOo(this);
                    y90Var.OooOo0(z90.o00Oo0);
                } else if (OooO0Oo2 == '\'') {
                    y90Var.OooOOo(this);
                    y90Var.OooOo0(z90.o00Ooo);
                } else if (OooO0Oo2 == '>') {
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                } else if (OooO0Oo2 != 65535) {
                    y90Var.OooOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOo0(z90.o00ooo);
                } else {
                    y90Var.OooOOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                }
            }
        }
    };
    public static final z90 ooOO = new z90("AfterDoctypeSystemKeyword", 60) { // from class: com.google.android.exoplayer2.util.z90.o00
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r' || OooO0Oo2 == ' ') {
                y90Var.OooOo0(z90.o00O0O);
            } else if (OooO0Oo2 == '\"') {
                y90Var.OooOOo(this);
                y90Var.OooOo0(z90.o00Oo0);
            } else if (OooO0Oo2 == '\'') {
                y90Var.OooOOo(this);
                y90Var.OooOo0(z90.o00Ooo);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 o00O0O = new z90("BeforeDoctypeSystemIdentifier", 61) { // from class: com.google.android.exoplayer2.util.z90.o00O0000
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 != '\t' && OooO0Oo2 != '\n' && OooO0Oo2 != '\f' && OooO0Oo2 != '\r' && OooO0Oo2 != ' ') {
                if (OooO0Oo2 == '\"') {
                    y90Var.OooOo0(z90.o00Oo0);
                } else if (OooO0Oo2 == '\'') {
                    y90Var.OooOo0(z90.o00Ooo);
                } else if (OooO0Oo2 == '>') {
                    y90Var.OooOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                } else if (OooO0Oo2 != 65535) {
                    y90Var.OooOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOo0(z90.o00ooo);
                } else {
                    y90Var.OooOOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                }
            }
        }
    };
    public static final z90 o00Oo0 = new z90("DoctypeSystemIdentifier_doubleQuoted", 62) { // from class: com.google.android.exoplayer2.util.z90.o0O0ooO
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o0.append((char) 65533);
            } else if (OooO0Oo2 == '\"') {
                y90Var.OooOo0(z90.o00o0O);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOO0.OooO0o0.append(OooO0Oo2);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 o00Ooo = new z90("DoctypeSystemIdentifier_singleQuoted", 63) { // from class: com.google.android.exoplayer2.util.z90.o00oOoo
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o0.append((char) 65533);
            } else if (OooO0Oo2 == '\'') {
                y90Var.OooOo0(z90.o00o0O);
            } else if (OooO0Oo2 == '>') {
                y90Var.OooOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 != 65535) {
                y90Var.OooOOO0.OooO0o0.append(OooO0Oo2);
            } else {
                y90Var.OooOOOo(this);
                y90Var.OooOOO0.OooO0o = true;
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final z90 o00o0O = new z90("AfterDoctypeSystemIdentifier", 64) { // from class: com.google.android.exoplayer2.util.z90.o00O000
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 != '\t' && OooO0Oo2 != '\n' && OooO0Oo2 != '\f' && OooO0Oo2 != '\r' && OooO0Oo2 != ' ') {
                if (OooO0Oo2 == '>') {
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                } else if (OooO0Oo2 != 65535) {
                    y90Var.OooOOo(this);
                    y90Var.OooOo0(z90.o00ooo);
                } else {
                    y90Var.OooOOOo(this);
                    y90Var.OooOOO0.OooO0o = true;
                    y90Var.OooOOO();
                    y90Var.OooOo0(z90.OooO0Oo);
                }
            }
        }
    };
    public static final z90 o00ooo = new z90("BogusDoctype", 65) { // from class: com.google.android.exoplayer2.util.z90.o00O000o
        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '>') {
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            } else if (OooO0Oo2 == 65535) {
                y90Var.OooOOO();
                y90Var.OooOo0(z90.OooO0Oo);
            }
        }
    };
    public static final char[] o00oO0o = {'\'', WebvttCueParser.CHAR_AMPERSAND, 0};
    public static final char[] o00oO0O = {'\"', WebvttCueParser.CHAR_AMPERSAND, 0};
    public static final char[] o0ooOO0 = {'\t', '\n', '\r', '\f', WebvttCueParser.CHAR_SPACE, WebvttCueParser.CHAR_SLASH, '=', WebvttCueParser.CHAR_GREATER_THAN, 0, '\"', '\'', WebvttCueParser.CHAR_LESS_THAN};
    public static final char[] o0ooOOo = {'\t', '\n', '\r', '\f', WebvttCueParser.CHAR_SPACE, WebvttCueParser.CHAR_AMPERSAND, WebvttCueParser.CHAR_GREATER_THAN, 0, '\"', '\'', WebvttCueParser.CHAR_LESS_THAN, '=', '`'};
    public static final String o0ooOoO = String.valueOf((char) 65533);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes6.dex */
    public final class OooOo00 extends z90 {
        public OooOo00(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.android.exoplayer2.util.z90
        public void OooOOO(y90 y90Var, o90 o90Var) {
            char OooOOo0 = o90Var.OooOOo0();
            if (OooOOo0 == 0) {
                y90Var.OooOOo(this);
                y90Var.OooO(o90Var.OooO0Oo());
            } else if (OooOOo0 == '&') {
                y90Var.OooO00o(z90.OooO0o0);
            } else if (OooOOo0 == '<') {
                y90Var.OooO00o(z90.OooOO0O);
            } else if (OooOOo0 != 65535) {
                y90Var.OooOO0(o90Var.OooO0o0());
            } else {
                y90Var.OooOO0O(new w90.OooO());
            }
        }
    }

    static {
        z90 o00o00 = new z90("CdataSection", 66) { // from class: com.google.android.exoplayer2.util.z90.o00O00
            @Override // com.google.android.exoplayer2.util.z90
            public void OooOOO(y90 y90Var, o90 o90Var) {
                y90Var.OooOO0(o90Var.OooOO0o("]]>"));
                o90Var.OooOo00("]]>");
                y90Var.OooOo0(z90.OooO0Oo);
            }
        };
        oo000o = o00o00;
        o0OOO0o = new z90[]{OooO0Oo, OooO0o0, OooO0o, OooO0oO, OooO0oo, OooO, OooOO0, OooOO0O, OooOO0o, OooOOO0, OooOOO, OooOOOO, OooOOOo, OooOOo0, OooOOo, OooOOoo, OooOo00, OooOo0, OooOo0O, OooOo0o, OooOo, OooOoO0, OooOoO, OooOoOO, OooOoo0, OooOoo, OooOooO, OooOooo, Oooo000, Oooo00O, Oooo00o, Oooo0, Oooo0O0, Oooo0OO, Oooo0o0, Oooo0o, Oooo0oO, Oooo0oo, Oooo, OoooO00, OoooO0, OoooO0O, OoooO, OoooOO0, o000oOoO, OoooOOO, OoooOOo, OoooOo0, OoooOoO, OoooOoo, Ooooo00, Ooooo0o, OooooO0, OooooOO, OooooOo, Oooooo0, Oooooo, OoooooO, Ooooooo, o0OoOo0, ooOO, o00O0O, o00Oo0, o00Ooo, o00o0O, o00ooo, o00o00};
        Arrays.sort(o00oO0o);
        Arrays.sort(o00oO0O);
        Arrays.sort(o0ooOO0);
        Arrays.sort(o0ooOOo);
    }

    public z90(String str, int i) {
    }

    public static void OooOO0o(y90 y90Var, o90 o90Var, z90 z90Var, z90 z90Var2) {
        if (o90Var.OooOoo0()) {
            String OooO0oo2 = o90Var.OooO0oo();
            y90Var.OooO0oo.append(OooO0oo2);
            y90Var.OooOO0(OooO0oo2);
            return;
        }
        char OooO0Oo2 = o90Var.OooO0Oo();
        if (OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r' || OooO0Oo2 == ' ' || OooO0Oo2 == '/' || OooO0Oo2 == '>') {
            if (y90Var.OooO0oo.toString().equals("script")) {
                y90Var.OooOo0(z90Var);
            } else {
                y90Var.OooOo0(z90Var2);
            }
            y90Var.OooO(OooO0Oo2);
            return;
        }
        o90Var.Oooo00o();
        y90Var.OooOo0(z90Var2);
    }

    public static void OooOOO0(y90 y90Var, o90 o90Var, z90 z90Var) {
        if (o90Var.OooOoo0()) {
            String OooO0oo2 = o90Var.OooO0oo();
            y90Var.OooO.OooOo0(OooO0oo2);
            y90Var.OooO0oo.append(OooO0oo2);
            return;
        }
        boolean z = false;
        boolean z2 = true;
        if (y90Var.OooOOoo() && !o90Var.OooOOo()) {
            char OooO0Oo2 = o90Var.OooO0Oo();
            if (OooO0Oo2 == '\t' || OooO0Oo2 == '\n' || OooO0Oo2 == '\f' || OooO0Oo2 == '\r' || OooO0Oo2 == ' ') {
                y90Var.OooOo0(Oooo0OO);
            } else if (OooO0Oo2 == '/') {
                y90Var.OooOo0(OoooO0O);
            } else if (OooO0Oo2 != '>') {
                y90Var.OooO0oo.append(OooO0Oo2);
                z = true;
            } else {
                y90Var.OooOOOO();
                y90Var.OooOo0(OooO0Oo);
            }
            z2 = z;
        }
        if (z2) {
            y90Var.OooOO0("</" + y90Var.OooO0oo.toString());
            y90Var.OooOo0(z90Var);
        }
    }

    public static void OooOOOO(y90 y90Var, z90 z90Var) {
        int[] OooO0Oo2 = y90Var.OooO0Oo(null, false);
        if (OooO0Oo2 == null) {
            y90Var.OooO(WebvttCueParser.CHAR_AMPERSAND);
        } else {
            y90Var.OooOO0o(OooO0Oo2);
        }
        y90Var.OooOo0(z90Var);
    }

    public static void OooOOOo(y90 y90Var, o90 o90Var, z90 z90Var, z90 z90Var2) {
        char OooOOo02 = o90Var.OooOOo0();
        if (OooOOo02 == 0) {
            y90Var.OooOOo(z90Var);
            o90Var.OooO00o();
            y90Var.OooO((char) 65533);
        } else if (OooOOo02 == '<') {
            y90Var.OooO00o(z90Var2);
        } else if (OooOOo02 != 65535) {
            y90Var.OooOO0(o90Var.OooOOO0(WebvttCueParser.CHAR_LESS_THAN, 0));
        } else {
            y90Var.OooOO0O(new w90.OooO());
        }
    }

    public static void OooOOo0(y90 y90Var, o90 o90Var, z90 z90Var, z90 z90Var2) {
        if (o90Var.OooOoo0()) {
            y90Var.OooO0oO(false);
            y90Var.OooOo0(z90Var);
            return;
        }
        y90Var.OooOO0("</");
        y90Var.OooOo0(z90Var2);
    }

    public static z90 valueOf(String str) {
        return (z90) Enum.valueOf(z90.class, str);
    }

    public static z90[] values() {
        return (z90[]) o0OOO0o.clone();
    }

    public abstract void OooOOO(y90 y90Var, o90 o90Var);

    public /* synthetic */ z90(String str, int i, OooOo00 oooOo00) {
        this(str, i);
    }
}
