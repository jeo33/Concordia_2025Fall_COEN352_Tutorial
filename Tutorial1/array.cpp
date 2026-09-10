#include <iostream>
using namespace std;

void change(int arr[]) {
    arr[0] = 100;
}

int main() {
    int a[] = {1, 2, 3};

    cout << sizeof(a) / sizeof(a[0]) << endl;

    change(a);

    cout << a[0] << endl;
}
