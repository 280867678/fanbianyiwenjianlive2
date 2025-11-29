package org.apache.mina.filter.util;

import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterAdapter;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestWrapper;

/* loaded from: classes2.dex */
public abstract class WriteRequestFilter extends IoFilterAdapter {
    protected abstract Object doFilterWrite(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) throws Exception;

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void filterWrite(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) throws Exception {
        Object doFilterWrite = doFilterWrite(nextFilter, ioSession, writeRequest);
        if (doFilterWrite == null || doFilterWrite == writeRequest.getMessage()) {
            nextFilter.filterWrite(ioSession, writeRequest);
        } else {
            nextFilter.filterWrite(ioSession, new FilteredWriteRequest(doFilterWrite, writeRequest));
        }
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void messageSent(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) throws Exception {
        if (writeRequest instanceof FilteredWriteRequest) {
            FilteredWriteRequest filteredWriteRequest = (FilteredWriteRequest) writeRequest;
            if (filteredWriteRequest.getParent() == this) {
                nextFilter.messageSent(ioSession, filteredWriteRequest.getParentRequest());
                return;
            }
        }
        nextFilter.messageSent(ioSession, writeRequest);
    }

    /* loaded from: classes2.dex */
    private class FilteredWriteRequest extends WriteRequestWrapper {
        private final Object filteredMessage;

        public FilteredWriteRequest(Object obj, WriteRequest writeRequest) {
            super(writeRequest);
            if (obj != null) {
                this.filteredMessage = obj;
                return;
            }
            throw new IllegalArgumentException("filteredMessage");
        }

        public WriteRequestFilter getParent() {
            return WriteRequestFilter.this;
        }

        @Override // org.apache.mina.core.write.WriteRequestWrapper, org.apache.mina.core.write.WriteRequest
        public Object getMessage() {
            return this.filteredMessage;
        }
    }
}
