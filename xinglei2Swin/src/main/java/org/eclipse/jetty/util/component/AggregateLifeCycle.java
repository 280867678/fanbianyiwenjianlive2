package org.eclipse.jetty.util.component;

import com.alipay.sdk.util.i;
import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class AggregateLifeCycle extends AbstractLifeCycle implements Destroyable, Dumpable {
    private static final Logger LOG = Log.getLogger(AggregateLifeCycle.class);
    private final List<Bean> _beans = new CopyOnWriteArrayList();
    private boolean _started = false;

    private class Bean {
        final Object _bean;
        volatile boolean _managed = true;

        Bean(Object obj) {
            this._bean = obj;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("{");
            stringBuilder.append(this._bean);
            stringBuilder.append(",");
            stringBuilder.append(this._managed);
            stringBuilder.append(i.d);
            return stringBuilder.toString();
        }
    }

    protected void doStart() throws Exception {
        for (Bean bean : this._beans) {
            if (bean._managed) {
                Object obj = bean._bean;
                if (obj instanceof LifeCycle) {
                    LifeCycle lifeCycle = (LifeCycle) obj;
                    if (!lifeCycle.isRunning()) {
                        lifeCycle.start();
                    }
                }
            }
        }
        this._started = true;
        super.doStart();
    }

    protected void doStop() throws Exception {
        this._started = false;
        super.doStop();
        List<Bean> arrayList = new ArrayList(this._beans);
        Collections.reverse(arrayList);
        for (Bean bean : arrayList) {
            if (bean._managed) {
                Object obj = bean._bean;
                if (obj instanceof LifeCycle) {
                    LifeCycle lifeCycle = (LifeCycle) obj;
                    if (lifeCycle.isRunning()) {
                        lifeCycle.stop();
                    }
                }
            }
        }
    }

    public void destroy() {
        List<Bean> arrayList = new ArrayList(this._beans);
        Collections.reverse(arrayList);
        for (Bean bean : arrayList) {
            if ((bean._bean instanceof Destroyable) && bean._managed) {
                ((Destroyable) bean._bean).destroy();
            }
        }
        this._beans.clear();
    }

    public boolean contains(Object obj) {
        for (Bean bean : this._beans) {
            if (bean._bean == obj) {
                return true;
            }
        }
        return null;
    }

    public boolean isManaged(Object obj) {
        for (Bean bean : this._beans) {
            if (bean._bean == obj) {
                return bean._managed;
            }
        }
        return null;
    }

    public boolean addBean(Object obj) {
        boolean z;
        if (obj instanceof LifeCycle) {
            if (((LifeCycle) obj).isStarted()) {
                z = false;
                return addBean(obj, z);
            }
        }
        z = true;
        return addBean(obj, z);
    }

    public boolean addBean(Object obj, boolean z) {
        if (contains(obj)) {
            return null;
        }
        Bean bean = new Bean(obj);
        bean._managed = z;
        this._beans.add(bean);
        if (obj instanceof LifeCycle) {
            LifeCycle lifeCycle = (LifeCycle) obj;
            if (z && this._started) {
                try {
                    lifeCycle.start();
                } catch (Object obj2) {
                    throw new RuntimeException(obj2);
                }
            }
        }
        return true;
    }

    public void manage(Object obj) {
        for (Bean bean : this._beans) {
            if (bean._bean == obj) {
                bean._managed = true;
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    public void unmanage(Object obj) {
        for (Bean bean : this._beans) {
            if (bean._bean == obj) {
                bean._managed = null;
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    public Collection<Object> getBeans() {
        return getBeans(Object.class);
    }

    public <T> List<T> getBeans(Class<T> cls) {
        List arrayList = new ArrayList();
        for (Bean bean : this._beans) {
            if (cls.isInstance(bean._bean)) {
                arrayList.add(bean._bean);
            }
        }
        return arrayList;
    }

    public <T> T getBean(Class<T> cls) {
        for (Bean bean : this._beans) {
            if (cls.isInstance(bean._bean)) {
                return bean._bean;
            }
        }
        return null;
    }

    public void removeBeans() {
        this._beans.clear();
    }

    public boolean removeBean(Object obj) {
        for (Bean bean : this._beans) {
            if (bean._bean == obj) {
                this._beans.remove(bean);
                return true;
            }
        }
        return null;
    }

    public void dumpStdErr() {
        try {
            dump(System.err, "");
        } catch (Throwable e) {
            LOG.warn(e);
        }
    }

    public String dump() {
        return dump((Dumpable) this);
    }

    public static String dump(Dumpable dumpable) {
        Appendable stringBuilder = new StringBuilder();
        try {
            dumpable.dump(stringBuilder, "");
        } catch (Dumpable dumpable2) {
            LOG.warn(dumpable2);
        }
        return stringBuilder.toString();
    }

    public void dump(Appendable appendable) throws IOException {
        dump(appendable, "");
    }

    protected void dumpThis(Appendable appendable) throws IOException {
        appendable.append(String.valueOf(this)).append(" - ").append(getState()).append(IOUtils.LINE_SEPARATOR_UNIX);
    }

    public static void dumpObject(Appendable appendable, Object obj) throws IOException {
        try {
            boolean z = obj instanceof LifeCycle;
            CharSequence charSequence = IOUtils.LINE_SEPARATOR_UNIX;
            if (z) {
                appendable.append(String.valueOf(obj)).append(" - ").append(AbstractLifeCycle.getState((LifeCycle) obj)).append(charSequence);
            } else {
                appendable.append(String.valueOf(obj)).append(charSequence);
            }
        } catch (Object obj2) {
            appendable.append(" => ").append(obj2.toString()).append('\n');
        }
    }

    public void dump(Appendable appendable, String str) throws IOException {
        dumpThis(appendable);
        int size = this._beans.size();
        if (size != 0) {
            int i = 0;
            for (Bean bean : this._beans) {
                i++;
                appendable.append(str).append(" +- ");
                if (bean._managed) {
                    Object obj = bean._bean;
                    if (obj instanceof Dumpable) {
                        Dumpable dumpable = (Dumpable) obj;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(i == size ? "    " : " |  ");
                        dumpable.dump(appendable, stringBuilder.toString());
                    } else {
                        dumpObject(appendable, obj);
                    }
                } else {
                    dumpObject(appendable, bean._bean);
                }
            }
            if (i != size) {
                appendable.append(str).append(" |\n");
            }
        }
    }

    public static void dump(Appendable appendable, String str, Collection<?>... collectionArr) throws IOException {
        if (collectionArr.length != 0) {
            int i;
            int i2 = 0;
            for (Collection size : collectionArr) {
                i2 += size.size();
            }
            if (i2 != 0) {
                i = 0;
                for (Collection it : collectionArr) {
                    for (Object next : it) {
                        i++;
                        appendable.append(str).append(" +- ");
                        if (next instanceof Dumpable) {
                            Dumpable dumpable = (Dumpable) next;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append(i == i2 ? "    " : " |  ");
                            dumpable.dump(appendable, stringBuilder.toString());
                        } else {
                            dumpObject(appendable, next);
                        }
                    }
                    if (i != i2) {
                        appendable.append(str).append(" |\n");
                    }
                }
            }
        }
    }
}
