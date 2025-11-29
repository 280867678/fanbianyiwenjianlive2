package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.util.Collection;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.HandlerContainer;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.component.AggregateLifeCycle;

public abstract class AbstractHandlerContainer extends AbstractHandler implements HandlerContainer {
    protected Object expandChildren(Object obj, Class<?> cls) {
        return obj;
    }

    public Handler[] getChildHandlers() {
        return (Handler[]) LazyList.toArray(expandChildren(null, null), Handler.class);
    }

    public Handler[] getChildHandlersByClass(Class<?> cls) {
        return (Handler[]) LazyList.toArray(expandChildren(null, cls), cls);
    }

    public <T extends Handler> T getChildHandlerByClass(Class<T> cls) {
        cls = expandChildren(null, cls);
        if (cls == null) {
            return null;
        }
        return (Handler) LazyList.get(cls, 0);
    }

    protected Object expandHandler(Handler handler, Object obj, Class<Handler> cls) {
        if (handler == null) {
            return obj;
        }
        if (cls == null || cls.isAssignableFrom(handler.getClass())) {
            obj = LazyList.add(obj, handler);
        }
        if (handler instanceof AbstractHandlerContainer) {
            obj = ((AbstractHandlerContainer) handler).expandChildren(obj, cls);
        } else if (handler instanceof HandlerContainer) {
            HandlerContainer handlerContainer = (HandlerContainer) handler;
            obj = LazyList.addArray(obj, cls == null ? handlerContainer.getChildHandlers() : handlerContainer.getChildHandlersByClass(cls));
        }
        return obj;
    }

    public static <T extends HandlerContainer> T findContainerOf(HandlerContainer handlerContainer, Class<T> cls, Handler handler) {
        if (handlerContainer != null) {
            if (handler != null) {
                handlerContainer = handlerContainer.getChildHandlersByClass(cls);
                if (handlerContainer != null) {
                    for (Object obj : handlerContainer) {
                        HandlerContainer handlerContainer2 = (HandlerContainer) obj;
                        Handler[] childHandlersByClass = handlerContainer2.getChildHandlersByClass(handler.getClass());
                        if (childHandlersByClass != null) {
                            for (Handler handler2 : childHandlersByClass) {
                                if (handler2 == handler) {
                                    return handlerContainer2;
                                }
                            }
                            continue;
                        }
                    }
                }
            }
        }
        return null;
    }

    public void dump(Appendable appendable, String str) throws IOException {
        dumpThis(appendable);
        AggregateLifeCycle.dump(appendable, str, new Collection[]{getBeans(), TypeUtil.asList(getHandlers())});
    }
}
