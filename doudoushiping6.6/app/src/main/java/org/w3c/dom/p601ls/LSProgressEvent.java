package org.w3c.dom.p601ls;

import org.w3c.dom.events.Event;

/* renamed from: org.w3c.dom.ls.LSProgressEvent */
/* loaded from: classes.dex */
public interface LSProgressEvent extends Event {
    LSInput getInput();

    int getPosition();

    int getTotalSize();
}
