package uob.oop;

public class Vector {
    private double[] doubElements;

    public Vector(double[] _elements) {
        //TODO Task 3.1 - 0.5 marks
        doubElements = _elements;
    }

    public double getElementatIndex(int _index) {
        //TODO Task 3.2 - 2 marks
        if (_index < doubElements.length) {
            return doubElements[_index]; //you need to modify the return value
        } else {
            return -1;
        }

    }

    public void setElementatIndex(double _value, int _index) {
        //TODO Task 3.3 - 2 marks
        if (_index < doubElements.length) {
            doubElements[_index] = _value;
        } else {
            doubElements[doubElements.length-1] = _value;
        }
    }

    public double[] getAllElements() {
        //TODO Task 3.4 - 0.5 marks
            return doubElements; //you need to modify the return value
    }

    public int getVectorSize() {
        //TODO Task 3.5 - 0.5 marks
        return doubElements.length; //you need to modify the return value
    }

    public Vector reSize(int _size) {
        //TODO Task 3.6 - 6 marks
        int x = _size;
        if (x == getVectorSize()||x <= 0) {
            return this;
        } else if (x < getVectorSize()) {;
            double[] newVector = new double[x];
            for (int i = 0; i < x; i++) {
                newVector[i] = getAllElements()[i];
            }
            Vector reSizedV = new Vector(newVector);
            return reSizedV;
        } else {
            double[] newVector = new double[x];
            for (int i = 0; i < x; i++) {
                if (i < getVectorSize()) {
                    newVector[i] = this.getAllElements()[i];
                } else {
                    newVector[i] = -1;
                }
            }
            Vector reSizedV = new Vector(newVector);
            return reSizedV;
        }
        //return null; //you need to modify the return value
    }

    public Vector add(Vector _v) {
        //TODO Task 3.7 - 2 marks
        int _vSize = _v.getVectorSize();
        int currentSize = getVectorSize();
        if (_vSize > currentSize) {
           doubElements = reSize(_vSize).getAllElements();
            currentSize = _vSize;
        } else if (_vSize < currentSize) {
            _v = _v.reSize(currentSize);
            _vSize = currentSize;
        }
        double[] addV = new double[currentSize];
        for (int i = 0; i < currentSize; i++) {
            addV[i] = _v.getAllElements()[i] + getAllElements()[i];
        }
        return new Vector(addV); //you need to modify the return value
    }

    public Vector subtraction(Vector _v) {
        //TODO Task 3.8 - 2 marks
        int _vSize = _v.getVectorSize();
        int currentSize = getVectorSize();
        if (_vSize > currentSize) {
            doubElements = reSize(_vSize).getAllElements();
            currentSize = _vSize;
        } else if (_vSize < currentSize) {
            _v = _v.reSize(currentSize);
            _vSize = currentSize;
        }
        double[] subV = new double[currentSize];
        for (int i = 0; i < currentSize; i++) {
            subV[i] = getAllElements()[i] - _v.getAllElements()[i];
        }
        return new Vector(subV); //you need to modify the return value
    }

    public double dotProduct(Vector _v) {
        //TODO Task 3.9 - 2 marks
        int _vSize = _v.getVectorSize();
        int currentSize = getVectorSize();
        if (_vSize > currentSize) {
            doubElements = reSize(_vSize).getAllElements();
            currentSize = _vSize;
        } else if (_vSize < currentSize) {
            _v = _v.reSize(currentSize);
            _vSize = currentSize;
        }
        double productV = 0.0;
        for (int i = 0; i < currentSize; i++) {
            productV = productV + (getAllElements()[i] * _v.getAllElements()[i]);
        }
        return productV; //you need to modify the return value
    }

    public double cosineSimilarity(Vector _v) {
        //TODO Task 3.10 - 6.5 marks
        int _vSize = _v.getVectorSize();
        int currentSize = getVectorSize();
        if (_vSize > currentSize) {
            doubElements = reSize(_vSize).getAllElements();
            currentSize = _vSize;
        } else if (_vSize < currentSize) {
            _v = _v.reSize(currentSize);
            _vSize = currentSize;
        }
        double v_sumOfSquares = 0.0;
        double current_sumOfSquares = 0.0;
        for (int i = 0; i < currentSize; i++) {
            v_sumOfSquares = v_sumOfSquares + Math.pow(_v.getAllElements()[i],2);
            current_sumOfSquares = current_sumOfSquares + Math.pow(getAllElements()[i],2);
        }
        double sqrt_vSum = Math.sqrt(v_sumOfSquares);
        double sqrt_currentSum = Math.sqrt(current_sumOfSquares);
        double product_vCurennt = this.dotProduct(_v);
        double cosineV = product_vCurennt / (sqrt_vSum * sqrt_currentSum);


        return cosineV; //you need to modify the return value
    }

    @Override
    public boolean equals(Object _obj) {
        Vector v = (Vector) _obj;
        boolean boolEquals = true;

        if (this.getVectorSize() != v.getVectorSize())
            return false;

        for (int i = 0; i < this.getVectorSize(); i++) {
            if (this.getElementatIndex(i) != v.getElementatIndex(i)) {
                boolEquals = false;
                break;
            }
        }
        return boolEquals;
    }

    @Override
    public String toString() {
        StringBuilder mySB = new StringBuilder();
        for (int i = 0; i < this.getVectorSize(); i++) {
            mySB.append(String.format("%.5f", doubElements[i])).append(",");
        }
        mySB.delete(mySB.length() - 1, mySB.length());
        return mySB.toString();
    }
}
