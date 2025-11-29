package defpackage;

import android.text.TextUtils;
import android.widget.EditText;
import com.one.fq.ad.R;
import com.one.tomato.utils.c0;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: CommentCheckUtil.java */
/* renamed from: yl  reason: default package */
/* loaded from: classes2.dex */
public class yl {
    private static char[] a = {',', '.', '!', '?', ':', ';', 65292, 12290, 65281, 65311, 65306, 65307};

    public static boolean a(EditText editText, String str) {
        if (TextUtils.isEmpty(str)) {
            c0.a((int) R.string.video_comment_submit_tip);
            return false;
        } else if (str.length() < 4) {
            c0.a((int) R.string.post_comment_content_short_tip);
            return false;
        } else if (a(str)) {
            return false;
        } else {
            if (b(str)) {
                c0.a((int) R.string.post_comment_content_number_tip);
                editText.setText("");
                return false;
            } else if (c(str)) {
                c0.a((int) R.string.post_comment_content_invalid_tip);
                editText.setText("");
                return false;
            } else if (a(str, 8)) {
                c0.a((int) R.string.post_comment_content_invalid_tip);
                editText.setText("");
                return false;
            } else if (b(str, 8)) {
                c0.a((int) R.string.post_comment_content_invalid_tip);
                editText.setText("");
                return false;
            } else if (!d(str)) {
                return true;
            } else {
                c0.a((int) R.string.post_comment_content_invalid_tip);
                editText.setText("");
                return false;
            }
        }
    }

    public static boolean b(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!b(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (a(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(String str) {
        List asList = Arrays.asList(a);
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (!asList.contains(Character.valueOf(charAt)) && !a(charAt)) {
                i++;
            }
        }
        if ((i * 100) / str.length() > 30) {
            c0.a((int) R.string.post_comment_content_invalid_tip);
            return true;
        } else if (i < 10) {
            return false;
        } else {
            c0.a((int) R.string.post_comment_content_invalid_tip);
            return true;
        }
    }

    private static boolean b(char c) {
        Pattern compile = Pattern.compile("[0-9]");
        return compile.matcher(c + "").matches();
    }

    public static boolean b(String str, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (b(str.charAt(i3))) {
                i2++;
            }
        }
        return i2 >= i;
    }

    public static boolean a(String str) {
        if (str.trim().length() < 270) {
            return false;
        }
        c0.a((int) R.string.post_comment_content_long_tip);
        return true;
    }

    public static boolean a(String str, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            i2 = (b(str) || !a(str.charAt(i3))) ? i2 + 1 : 0;
        }
        return i2 >= i;
    }

    private static boolean a(char c) {
        Pattern compile = Pattern.compile("[\\u4E00-\\u9FA5|0-9|a-z|A-Z]");
        return compile.matcher(c + "").matches();
    }
}
