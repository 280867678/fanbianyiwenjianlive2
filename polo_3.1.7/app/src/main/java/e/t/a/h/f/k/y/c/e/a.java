package e.t.a.h.f.k.y.c.e;

import android.view.MotionEvent;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

/* compiled from: LogPrinterParser.java */
/* loaded from: classes2.dex */
public class a {
    public static String a(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        if (objArr != null) {
            if (objArr.length > 1) {
                sb.append(" {  ");
            }
            int i2 = 0;
            for (Object obj : objArr) {
                sb.append("params【");
                sb.append(i2);
                sb.append("】");
                sb.append(" = ");
                sb.append(a(obj));
                if (i2 < objArr.length - 1) {
                    sb.append(" , ");
                }
                i2++;
            }
            if (objArr.length > 1) {
                sb.append("  }");
            }
        }
        return sb.toString();
    }

    public static String a(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Throwable) {
            return a((Throwable) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Map) {
            return a((Map) obj);
        }
        if (obj instanceof MotionEvent) {
            return a((MotionEvent) obj);
        }
        return String.valueOf(obj);
    }

    public static String a(MotionEvent motionEvent) {
        return a(motionEvent.getAction());
    }

    public static String a(int i2) {
        switch (i2) {
            case 0:
                return "ACTION_DOWN";
            case 1:
                return "ACTION_UP";
            case 2:
                return "ACTION_MOVE";
            case 3:
                return "ACTION_CANCEL";
            case 4:
                return "ACTION_OUTSIDE";
            case 5:
            case 6:
            default:
                int i3 = (65280 & i2) >> 8;
                int i4 = i2 & 255;
                if (i4 == 5) {
                    return "ACTION_POINTER_DOWN(" + i3 + ")";
                } else if (i4 != 6) {
                    return Integer.toString(i2);
                } else {
                    return "ACTION_POINTER_UP(" + i3 + ")";
                }
            case 7:
                return "ACTION_HOVER_MOVE";
            case 8:
                return "ACTION_SCROLL";
            case 9:
                return "ACTION_HOVER_ENTER";
            case 10:
                return "ACTION_HOVER_EXIT";
            case 11:
                return "ACTION_BUTTON_PRESS";
            case 12:
                return "ACTION_BUTTON_RELEASE";
        }
    }

    public static String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        String obj = stringWriter.toString();
        printWriter.close();
        return obj;
    }

    public static String a(Map map) {
        if (map == null) {
            return "map is null";
        }
        if (map.isEmpty()) {
            return "map is empty";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("{");
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("\t");
        for (Map.Entry entry : map.entrySet()) {
            sb.append(String.format("\t%1$s : %2$s", String.valueOf(entry.getKey()), String.valueOf(entry.getValue())));
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        sb.append("}");
        return sb.toString();
    }

    public static String a(List list) {
        if (list == null) {
            return "list is null";
        }
        if (list.isEmpty()) {
            return "list is empty";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("{\n ");
        for (Object obj : list) {
            if (obj instanceof List) {
                sb.append(a((List) obj));
            } else {
                sb.append(String.valueOf(obj));
                sb.append(" ,\n ");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
