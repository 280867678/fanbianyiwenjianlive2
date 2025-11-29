package org.dom4j.p120io;

import org.dom4j.ElementPath;

/* renamed from: org.dom4j.io.PruningDispatchHandler */
class PruningDispatchHandler extends DispatchHandler {
    PruningDispatchHandler() {
    }

    @Override // org.dom4j.ElementHandler, org.dom4j.p120io.DispatchHandler
    public void onEnd(ElementPath elementPath) {
        super.onEnd(elementPath);
        if (getActiveHandlerCount() == 0) {
            elementPath.getCurrent().detach();
        }
    }
}
