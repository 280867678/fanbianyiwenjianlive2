package com.slzhibo.library.ui.view.widget.pop.util.log;

import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import com.alipay.sdk.util.i;
import com.seven.movie.common.utils.IOUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

class LogPrinterParser {
    LogPrinterParser() {
    }

    static String parseContent(Object... objArr) {
        StringBuilder stringBuilder = new StringBuilder();
        if (objArr != null) {
            if (objArr.length > 1) {
                stringBuilder.append(" {  ");
            }
            int i = 0;
            for (Object obj : objArr) {
                stringBuilder.append("params【");
                stringBuilder.append(i);
                stringBuilder.append("】");
                stringBuilder.append(" = ");
                stringBuilder.append(parseContentInternal(obj));
                if (i < objArr.length - 1) {
                    stringBuilder.append(" , ");
                }
                i++;
            }
            if (objArr.length > 1) {
                stringBuilder.append("  }");
            }
        }
        return stringBuilder.toString();
    }

    private static String parseContentInternal(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Throwable) {
            return fromThrowable((Throwable) obj);
        }
        if (obj instanceof List) {
            return fromList((List) obj);
        }
        if (obj instanceof Map) {
            return fromMap((Map) obj);
        }
        if (obj instanceof MotionEvent) {
            return fromMotionEvent((MotionEvent) obj);
        }
        return String.valueOf(obj);
    }

    private static String fromMotionEvent(MotionEvent motionEvent) {
        return actionToString(motionEvent.getAction());
    }

    public static String actionToString(int i) {
        switch (i) {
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
            default:
                int i2 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK & i) >> 8;
                int i3 = i & 255;
                String str = ")";
                if (i3 == 5) {
                    i = new StringBuilder();
                    i.append("ACTION_POINTER_DOWN(");
                    i.append(i2);
                    i.append(str);
                    return i.toString();
                } else if (i3 != 6) {
                    return Integer.toString(i);
                } else {
                    i = new StringBuilder();
                    i.append("ACTION_POINTER_UP(");
                    i.append(i2);
                    i.append(str);
                    return i.toString();
                }
        }
    }

    static String fromThrowable(Throwable th) {
        Writer stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        for (th = th.getCause(); th != null; th = th.getCause()) {
            th.printStackTrace(printWriter);
        }
        th = stringWriter.toString();
        printWriter.close();
        return th;
    }

    static String fromMap(Map map) {
        if (map == null) {
            return "map is null";
        }
        if (map.isEmpty()) {
            return "map is empty";
        }
        StringBuilder stringBuilder = new StringBuilder();
        String str = IOUtils.LINE_SEPARATOR_UNIX;
        stringBuilder.append(str);
        stringBuilder.append("{");
        stringBuilder.append(str);
        stringBuilder.append("\t");
        for (Entry entry : map.entrySet()) {
            stringBuilder.append(String.format("\t%1$s : %2$s", new Object[]{String.valueOf(entry.getKey()), String.valueOf(entry.getValue())}));
            stringBuilder.append(str);
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    static String fromList(List list) {
        if (list == null) {
            return "list is null";
        }
        if (list.isEmpty()) {
            return "list is empty";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
        stringBuilder.append("{\n ");
        for (Object next : list) {
            if (next instanceof List) {
                stringBuilder.append(fromList((List) next));
            } else {
                stringBuilder.append(next);
                stringBuilder.append(" ,\n ");
            }
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }
}
