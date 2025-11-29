package org.apache.mina.core.filterchain;

import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.session.IdleStatus;
import org.apache.mina.core.session.IoEvent;
import org.apache.mina.core.session.IoEventType;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.WriteRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: classes2.dex */
public class IoFilterEvent extends IoEvent {
    private final IoFilter.NextFilter nextFilter;
    private static final Logger LOGGER = LoggerFactory.getLogger(IoFilterEvent.class);
    private static final boolean DEBUG = LOGGER.isDebugEnabled();

    public IoFilterEvent(IoFilter.NextFilter nextFilter, IoEventType ioEventType, IoSession ioSession, Object obj) {
        super(ioEventType, ioSession, obj);
        if (nextFilter != null) {
            this.nextFilter = nextFilter;
            return;
        }
        throw new IllegalArgumentException("nextFilter must not be null");
    }

    public IoFilter.NextFilter getNextFilter() {
        return this.nextFilter;
    }

    @Override // org.apache.mina.core.session.IoEvent
    public void fire() {
        IoSession session = getSession();
        IoFilter.NextFilter nextFilter = getNextFilter();
        IoEventType type = getType();
        if (DEBUG) {
            LOGGER.debug("Firing a {} event for session {}", type, Long.valueOf(session.getId()));
        }
        switch (type) {
            case MESSAGE_RECEIVED:
                nextFilter.messageReceived(session, getParameter());
                break;
            case MESSAGE_SENT:
                nextFilter.messageSent(session, (WriteRequest) getParameter());
                break;
            case WRITE:
                nextFilter.filterWrite(session, (WriteRequest) getParameter());
                break;
            case CLOSE:
                nextFilter.filterClose(session);
                break;
            case EXCEPTION_CAUGHT:
                nextFilter.exceptionCaught(session, (Throwable) getParameter());
                break;
            case SESSION_IDLE:
                nextFilter.sessionIdle(session, (IdleStatus) getParameter());
                break;
            case SESSION_OPENED:
                nextFilter.sessionOpened(session);
                break;
            case SESSION_CREATED:
                nextFilter.sessionCreated(session);
                break;
            case SESSION_CLOSED:
                nextFilter.sessionClosed(session);
                break;
            default:
                throw new IllegalArgumentException("Unknown event type: " + type);
        }
        if (DEBUG) {
            LOGGER.debug("Event {} has been fired for session {}", type, Long.valueOf(session.getId()));
        }
    }
}
