#include <iostream>
using namespace std;

class MyObject {
public:
    int value;
    MyObject(int value) { this->value = value; }
};

void modifyPrimitive(int x) {
    cout << "Inside modifyPrimitive: x's value is " << x << endl;
    x = 100;
}

void modifyObjectState(MyObject obj) {
    cout << "Inside modifyObjectState: address of obj is " << &obj << endl;
    obj.value = 200;
}

void reassignObject(MyObject* obj) {
    cout << "Inside reassignObject: address of obj is " << obj << endl;
    MyObject* newObj = new MyObject(300);
    obj = newObj;
    cout << "Inside reassignObject after reassignment: address of obj is now " << obj << endl;
    delete newObj;
}

int main() {
    int myNum = 10;

    cout << "Original primitive value: " << myNum << endl;
    modifyPrimitive(myNum);
    cout << "After modifyPrimitive: " << myNum << endl;

    MyObject myObj(10);

    cout << "\nOriginal object address: " << &myObj << endl;
    cout << "Original object value: " << myObj.value << endl;
    modifyObjectState(myObj);
    cout << "After modifyObjectState: " << myObj.value << endl;

    MyObject* anotherObj = new MyObject(10);

    cout << "\nOriginal object address before reassign: " << anotherObj << endl;
    cout << "Original object value before reassign: " << anotherObj->value << endl;
    reassignObject(anotherObj);
    cout << "After reassignObject: " << anotherObj->value << endl;
    cout << "Object address after reassignObject: " << anotherObj << endl;

    delete anotherObj;

    return 0;
}