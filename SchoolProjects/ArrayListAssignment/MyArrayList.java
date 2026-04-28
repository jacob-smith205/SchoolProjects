import java.util.NoSuchElementException;

// Complete the implementation of your MyArrayList class in this file


public class MyArrayList implements MyList {
    // Implement the required fields and methods here
	private int capacity = 8;
	private int size;
	private Object[] storage = new Object[capacity];
    
	public void makeCapacity(int minCapacity) {
		if (minCapacity < this.size || minCapacity == this.capacity) {return;}
		this.capacity = (minCapacity > 8) ? minCapacity : 8;
		Object[] temp = new Object[this.capacity];
		for (int i = 0; i < this.storage.length; i++) {
			temp[i] = this.storage[i];
		}
		this.storage = temp;
		
	}
	
	public void trimExcess() {
		makeCapacity(this.size - 1);
	}
	
	@Override
	public void addToEnd(Object o) {
		// TODO Auto-generated method stub
		if(this.size >= this.capacity) { 
			makeCapacity(this.capacity * 2);
		} 
		this.storage[this.size]= o;
		this.size++;		
	}

	@Override
	public void insertAt(int index, Object o) throws NoSuchElementException {
		// TODO Auto-generated method stub
		if (index < 0 || index > this.size) {throw new NoSuchElementException();}
		if (this.size == this.capacity) {
			makeCapacity(this.capacity * 2);
		}
		for (int i = this.size - 1; i >= index; i--) {		
			this.storage[i + 1] = this.storage[i];
		}
		this.storage[index] = o;
		this.size++;
	}

	@Override
	public void removeAt(int index) throws NoSuchElementException {
		// TODO Auto-generated method stub
		if (index < 0 || index >= this.size) {throw new NoSuchElementException();};
		for (int i = index; i < this.size - 1; i++) {
			this.storage[i] = this.storage[i + 1];
		}
		this.size--;
	}

	@Override
	public Object getAt(int index) throws NoSuchElementException {
		// TODO Auto-generated method stub
		if (index < 0 || index >= this.size) {throw new NoSuchElementException(); }
		
		return this.storage[index];
	}

	@Override
	public int getSize() {
		// TODO Auto-generated method stub
		return this.size;
	}   
    
   
    // Do not alter the code below 
    @Override
    public MyListIterator getIterator() {
        return new MyArrayListIterator();
    }
    
    private class MyArrayListIterator implements MyListIterator {
        int currentIndex = -1;

        @Override
        public Object next() {
            ++currentIndex;
			return storage[currentIndex];
        }

        @Override
        public boolean hasNext() {
            return currentIndex < size - 1;
        }
    }

	
}