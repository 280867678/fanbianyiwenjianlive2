package org.eclipse.jetty.servlet;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.EnumSet;
import javax.servlet.DispatcherType;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.Dumpable;

public class FilterMapping implements Dumpable {
    public static final int ALL = 31;
    public static final int ASYNC = 16;
    public static final int DEFAULT = 0;
    public static final int ERROR = 8;
    public static final int FORWARD = 2;
    public static final int INCLUDE = 4;
    public static final int REQUEST = 1;
    private int _dispatches = 0;
    private String _filterName;
    private transient FilterHolder _holder;
    private String[] _pathSpecs;
    private String[] _servletNames;

    /* renamed from: org.eclipse.jetty.servlet.FilterMapping$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$javax$servlet$DispatcherType = new int[DispatcherType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = javax.servlet.DispatcherType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$javax$servlet$DispatcherType = r0;
            r0 = $SwitchMap$javax$servlet$DispatcherType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = javax.servlet.DispatcherType.REQUEST;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$javax$servlet$DispatcherType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = javax.servlet.DispatcherType.ASYNC;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$javax$servlet$DispatcherType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = javax.servlet.DispatcherType.FORWARD;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$javax$servlet$DispatcherType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = javax.servlet.DispatcherType.INCLUDE;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$javax$servlet$DispatcherType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = javax.servlet.DispatcherType.ERROR;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.FilterMapping.1.<clinit>():void");
        }
    }

    public static DispatcherType dispatch(String str) {
        if ("request".equalsIgnoreCase(str)) {
            return DispatcherType.REQUEST;
        }
        if ("forward".equalsIgnoreCase(str)) {
            return DispatcherType.FORWARD;
        }
        if ("include".equalsIgnoreCase(str)) {
            return DispatcherType.INCLUDE;
        }
        if ("error".equalsIgnoreCase(str)) {
            return DispatcherType.ERROR;
        }
        if ("async".equalsIgnoreCase(str)) {
            return DispatcherType.ASYNC;
        }
        throw new IllegalArgumentException(str);
    }

    public static int dispatch(DispatcherType dispatcherType) {
        int i = AnonymousClass1.$SwitchMap$javax$servlet$DispatcherType[dispatcherType.ordinal()];
        if (i == 1) {
            return 1;
        }
        int i2 = 2;
        if (i == 2) {
            return 16;
        }
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                if (i == 5) {
                    return 8;
                }
                throw new IllegalArgumentException(dispatcherType.toString());
            }
        }
        return i2;
    }

    boolean appliesTo(String str, int i) {
        if (appliesTo(i) != 0) {
            i = 0;
            while (true) {
                String[] strArr = this._pathSpecs;
                if (i >= strArr.length) {
                    break;
                } else if (strArr[i] != null && PathMap.match(strArr[i], str, true)) {
                    return true;
                } else {
                    i++;
                }
            }
        }
        return false;
    }

    boolean appliesTo(int i) {
        int i2 = this._dispatches;
        boolean z = false;
        if (i2 == 0) {
            if (i == 1 || (i == 16 && this._holder.isAsyncSupported() != 0)) {
                z = true;
            }
            return z;
        }
        if ((i & i2) != 0) {
            z = true;
        }
        return z;
    }

    public String getFilterName() {
        return this._filterName;
    }

    FilterHolder getFilterHolder() {
        return this._holder;
    }

    public String[] getPathSpecs() {
        return this._pathSpecs;
    }

    public void setDispatcherTypes(EnumSet<DispatcherType> enumSet) {
        this._dispatches = 0;
        if (enumSet != null) {
            if (enumSet.contains(DispatcherType.ERROR)) {
                this._dispatches |= 8;
            }
            if (enumSet.contains(DispatcherType.FORWARD)) {
                this._dispatches |= 2;
            }
            if (enumSet.contains(DispatcherType.INCLUDE)) {
                this._dispatches |= 4;
            }
            if (enumSet.contains(DispatcherType.REQUEST)) {
                this._dispatches |= 1;
            }
            if (enumSet.contains(DispatcherType.ASYNC) != null) {
                this._dispatches |= 16;
            }
        }
    }

    public void setDispatches(int i) {
        this._dispatches = i;
    }

    public void setFilterName(String str) {
        this._filterName = str;
    }

    void setFilterHolder(FilterHolder filterHolder) {
        this._holder = filterHolder;
        setFilterName(filterHolder.getName());
    }

    public void setPathSpecs(String[] strArr) {
        this._pathSpecs = strArr;
    }

    public void setPathSpec(String str) {
        this._pathSpecs = new String[]{str};
    }

    public String[] getServletNames() {
        return this._servletNames;
    }

    public void setServletNames(String[] strArr) {
        this._servletNames = strArr;
    }

    public void setServletName(String str) {
        this._servletNames = new String[]{str};
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(TypeUtil.asList(this._pathSpecs));
        stringBuilder.append("/");
        stringBuilder.append(TypeUtil.asList(this._servletNames));
        stringBuilder.append("==");
        stringBuilder.append(this._dispatches);
        stringBuilder.append("=>");
        stringBuilder.append(this._filterName);
        return stringBuilder.toString();
    }

    public void dump(Appendable appendable, String str) throws IOException {
        appendable.append(String.valueOf(this)).append(IOUtils.LINE_SEPARATOR_UNIX);
    }

    public String dump() {
        return AggregateLifeCycle.dump(this);
    }
}
