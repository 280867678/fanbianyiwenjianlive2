package com.zzhoujay.richtext.ext;

import android.graphics.Color;
import android.text.Editable;
import android.text.Html;
import android.widget.TextView;
import com.zzhoujay.markdown.style.CodeSpan;
import com.zzhoujay.markdown.style.MarkDownBulletSpan;
import java.lang.ref.SoftReference;
import java.util.Stack;
import org.xml.sax.XMLReader;

public class HtmlTagHandler implements Html.TagHandler {
    private static final int code_color = Color.parseColor("#F0F0F0");
    private static final int h1_color = Color.parseColor("#333333");
    private int index = 0;
    private Stack<Boolean> list = new Stack<>();
    private Stack<Integer> stack = new Stack<>();
    private SoftReference<TextView> textViewSoftReference;

    public HtmlTagHandler(TextView textView) {
        this.textViewSoftReference = new SoftReference<>(textView);
    }

    public void handleTag(boolean z, String str, Editable editable, XMLReader xMLReader) {
        int i;
        if (z) {
            startTag(str, editable, xMLReader);
            this.stack.push(Integer.valueOf(editable.length()));
            return;
        }
        if (this.stack.isEmpty()) {
            i = 0;
        } else {
            i = this.stack.pop().intValue();
        }
        reallyHandler(i, editable.length(), str.toLowerCase(), editable, xMLReader);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004b  */
    private void startTag(String str, Editable editable, XMLReader xMLReader) {
        char c;
        String lowerCase = str.toLowerCase();
        int hashCode = lowerCase.hashCode();
        if (hashCode != 3549) {
            if (hashCode != 3735) {
                if (hashCode == 111267 && lowerCase.equals("pre")) {
                    c = 2;
                    if (c != 0) {
                        this.list.push(true);
                        editable.append('\n');
                        return;
                    } else if (c == 1) {
                        this.list.push(false);
                        editable.append('\n');
                        return;
                    } else {
                        return;
                    }
                }
            } else if (lowerCase.equals("ul")) {
                c = 0;
                if (c != 0) {
                }
            }
        } else if (lowerCase.equals("ol")) {
            c = 1;
            if (c != 0) {
            }
        }
        c = 65535;
        if (c != 0) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a1  */
    private void reallyHandler(int i, int i2, String str, Editable editable, XMLReader xMLReader) {
        char c;
        String lowerCase = str.toLowerCase();
        int hashCode = lowerCase.hashCode();
        int i3 = -1;
        if (hashCode != 3453) {
            if (hashCode != 3549) {
                if (hashCode != 3735) {
                    if (hashCode == 3059181 && lowerCase.equals("code")) {
                        c = 0;
                        if (c == 0) {
                            editable.setSpan(new CodeSpan(code_color), i, i2, 33);
                            return;
                        } else if (c == 1 || c == 2) {
                            editable.append('\n');
                            if (!this.list.isEmpty()) {
                                this.list.pop();
                                return;
                            }
                            return;
                        } else if (c == 3) {
                            if (this.list.peek().booleanValue()) {
                                this.index = 0;
                            } else {
                                i3 = this.index + 1;
                                this.index = i3;
                            }
                            editable.append('\n');
                            TextView textView = this.textViewSoftReference.get();
                            if (textView != null) {
                                editable.setSpan(new MarkDownBulletSpan(this.list.size() - 1, h1_color, i3, textView), i, editable.length(), 33);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else if (lowerCase.equals("ul")) {
                    c = 2;
                    if (c == 0) {
                    }
                }
            } else if (lowerCase.equals("ol")) {
                c = 1;
                if (c == 0) {
                }
            }
        } else if (lowerCase.equals("li")) {
            c = 3;
            if (c == 0) {
            }
        }
        c = 65535;
        if (c == 0) {
        }
    }
}
