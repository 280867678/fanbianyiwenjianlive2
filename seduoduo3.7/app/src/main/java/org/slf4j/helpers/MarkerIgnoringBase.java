package org.slf4j.helpers;

import org.slf4j.Logger;

/* loaded from: classes3.dex */
public abstract class MarkerIgnoringBase extends NamedLoggerBase implements Logger {
    public String toString() {
        return getClass().getName() + "(" + getName() + ")";
    }
}
