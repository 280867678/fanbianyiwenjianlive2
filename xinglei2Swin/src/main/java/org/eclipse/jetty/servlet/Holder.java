package org.eclipse.jetty.servlet;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import javax.servlet.Registration.Dynamic;
import javax.servlet.ServletContext;
import javax.servlet.UnavailableException;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.Dumpable;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class Holder<T> extends AbstractLifeCycle implements Dumpable {
    private static final Logger LOG = Log.getLogger(Holder.class);
    protected boolean _asyncSupported;
    protected transient Class<? extends T> _class;
    protected String _className;
    protected String _displayName;
    protected boolean _extInstance;
    protected final Map<String, String> _initParams = new HashMap(3);
    protected String _name;
    protected ServletHandler _servletHandler;
    private final Source _source;

    protected class HolderConfig {
        protected HolderConfig() {
        }

        public ServletContext getServletContext() {
            return Holder.this._servletHandler.getServletContext();
        }

        public String getInitParameter(String str) {
            return Holder.this.getInitParameter(str);
        }

        public Enumeration getInitParameterNames() {
            return Holder.this.getInitParameterNames();
        }
    }

    protected class HolderRegistration implements Dynamic {
        protected HolderRegistration() {
        }

        public void setAsyncSupported(boolean z) {
            Holder.this.illegalStateIfContextStarted();
            Holder.this.setAsyncSupported(z);
        }

        public void setDescription(String str) {
            if (Holder.LOG.isDebugEnabled()) {
                Logger access$000 = Holder.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(" is ");
                stringBuilder.append(str);
                access$000.debug(stringBuilder.toString(), new Object[0]);
            }
        }

        public String getClassName() {
            return Holder.this.getClassName();
        }

        public String getInitParameter(String str) {
            return Holder.this.getInitParameter(str);
        }

        public Map<String, String> getInitParameters() {
            return Holder.this.getInitParameters();
        }

        public String getName() {
            return Holder.this.getName();
        }

        public boolean setInitParameter(String str, String str2) {
            Holder.this.illegalStateIfContextStarted();
            if (str == null) {
                throw new IllegalArgumentException("init parameter name required");
            } else if (str2 == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("non-null value required for init parameter ");
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (Holder.this.getInitParameter(str) != null) {
                return null;
            } else {
                Holder.this.setInitParameter(str, str2);
                return true;
            }
        }

        public Set<String> setInitParameters(Map<String, String> map) {
            Holder.this.illegalStateIfContextStarted();
            Set<String> set = null;
            for (Entry entry : map.entrySet()) {
                if (entry.getKey() == null) {
                    throw new IllegalArgumentException("init parameter name required");
                } else if (entry.getValue() == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("non-null value required for init parameter ");
                    stringBuilder.append((String) entry.getKey());
                    throw new IllegalArgumentException(stringBuilder.toString());
                } else if (Holder.this.getInitParameter((String) entry.getKey()) != null) {
                    if (set == null) {
                        set = new HashSet();
                    }
                    set.add(entry.getKey());
                }
            }
            if (set != null) {
                return set;
            }
            Holder.this.getInitParameters().putAll(map);
            return Collections.emptySet();
        }
    }

    /* renamed from: org.eclipse.jetty.servlet.Holder$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$eclipse$jetty$servlet$Holder$Source = new int[Source.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.eclipse.jetty.servlet.Holder.Source.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$eclipse$jetty$servlet$Holder$Source = r0;
            r0 = $SwitchMap$org$eclipse$jetty$servlet$Holder$Source;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.eclipse.jetty.servlet.Holder.Source.JAVAX_API;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$eclipse$jetty$servlet$Holder$Source;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.eclipse.jetty.servlet.Holder.Source.DESCRIPTOR;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$eclipse$jetty$servlet$Holder$Source;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = org.eclipse.jetty.servlet.Holder.Source.ANNOTATION;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.Holder.1.<clinit>():void");
        }
    }

    public enum Source {
        EMBEDDED,
        JAVAX_API,
        DESCRIPTOR,
        ANNOTATION
    }

    public void destroyInstance(Object obj) throws Exception {
    }

    protected Holder(Source source) {
        this._source = source;
        source = AnonymousClass1.$SwitchMap$org$eclipse$jetty$servlet$Holder$Source[this._source.ordinal()];
        if (source == 1 || source == 2 || source == 3) {
            this._asyncSupported = null;
        } else {
            this._asyncSupported = true;
        }
    }

    public Source getSource() {
        return this._source;
    }

    public boolean isInstance() {
        return this._extInstance;
    }

    public void doStart() throws Exception {
        if (this._class == null) {
            String str = this._className;
            if (str == null || str.equals("")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No class for Servlet or Filter for ");
                stringBuilder.append(this._name);
                throw new UnavailableException(stringBuilder.toString());
            }
        }
        if (this._class == null) {
            try {
                this._class = Loader.loadClass(Holder.class, this._className);
                if (LOG.isDebugEnabled()) {
                    LOG.debug("Holding {}", new Object[]{this._class});
                }
            } catch (Throwable e) {
                LOG.warn(e);
                throw new UnavailableException(e.getMessage());
            }
        }
    }

    public void doStop() throws Exception {
        if (!this._extInstance) {
            this._class = null;
        }
    }

    public String getClassName() {
        return this._className;
    }

    public Class<? extends T> getHeldClass() {
        return this._class;
    }

    public String getDisplayName() {
        return this._displayName;
    }

    public String getInitParameter(String str) {
        Map map = this._initParams;
        if (map == null) {
            return null;
        }
        return (String) map.get(str);
    }

    public Enumeration getInitParameterNames() {
        Map map = this._initParams;
        if (map == null) {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }
        return Collections.enumeration(map.keySet());
    }

    public Map<String, String> getInitParameters() {
        return this._initParams;
    }

    public String getName() {
        return this._name;
    }

    public ServletHandler getServletHandler() {
        return this._servletHandler;
    }

    public void setClassName(String str) {
        this._className = str;
        this._class = null;
    }

    public void setHeldClass(Class<? extends T> cls) {
        this._class = cls;
        if (cls != null) {
            this._className = cls.getName();
            if (this._name == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(cls.getName());
                stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                stringBuilder.append(hashCode());
                this._name = stringBuilder.toString();
            }
        }
    }

    public void setDisplayName(String str) {
        this._displayName = str;
    }

    public void setInitParameter(String str, String str2) {
        this._initParams.put(str, str2);
    }

    public void setInitParameters(Map<String, String> map) {
        this._initParams.clear();
        this._initParams.putAll(map);
    }

    public void setName(String str) {
        this._name = str;
    }

    public void setServletHandler(ServletHandler servletHandler) {
        this._servletHandler = servletHandler;
    }

    public void setAsyncSupported(boolean z) {
        this._asyncSupported = z;
    }

    public boolean isAsyncSupported() {
        return this._asyncSupported;
    }

    public String toString() {
        return this._name;
    }

    protected void illegalStateIfContextStarted() {
        ServletHandler servletHandler = this._servletHandler;
        if (servletHandler != null) {
            Context context = (Context) servletHandler.getServletContext();
            if (context == null) {
                return;
            }
            if (context.getContextHandler().isStarted()) {
                throw new IllegalStateException("Started");
            }
        }
    }

    public void dump(Appendable appendable, String str) throws IOException {
        appendable.append(this._name).append("==").append(this._className).append(" - ").append(AbstractLifeCycle.getState(this)).append(IOUtils.LINE_SEPARATOR_UNIX);
        AggregateLifeCycle.dump(appendable, str, new Collection[]{this._initParams.entrySet()});
    }

    public String dump() {
        return AggregateLifeCycle.dump(this);
    }
}
