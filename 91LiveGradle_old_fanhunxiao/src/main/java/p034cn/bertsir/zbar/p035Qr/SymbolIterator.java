package p034cn.bertsir.zbar.p035Qr;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: cn.bertsir.zbar.Qr.SymbolIterator */
public class SymbolIterator implements Iterator<Symbol> {
    private Symbol current;

    SymbolIterator(Symbol symbol) {
        this.current = symbol;
    }

    public boolean hasNext() {
        return this.current != null;
    }

    @Override // java.util.Iterator
    public Symbol next() {
        Symbol symbol = this.current;
        if (symbol != null) {
            long next = symbol.next();
            if (next != 0) {
                this.current = new Symbol(next);
            } else {
                this.current = null;
            }
            return symbol;
        }
        throw new NoSuchElementException("access past end of SymbolIterator");
    }

    public void remove() {
        throw new UnsupportedOperationException("SymbolIterator is immutable");
    }
}
